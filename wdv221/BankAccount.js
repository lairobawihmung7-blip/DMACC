class BankAccount {
  constructor(inBalance = 0) {
    const initial = Number(inBalance);
    this._accountNumber = "";
    this._accountName = "";
    this._accountBalance = Number.isFinite(initial) && initial >= 0 ? initial : 0;
    this._accountTransactions = [];
  }

  get accountNumber() {
    return this._accountNumber;
  }

  set accountNumber(value) {
    if (typeof value !== "string" && typeof value !== "number") {
      throw new TypeError("Account number must be a string or number.");
    }
    this._accountNumber = String(value).trim();
  }

  get accountName() {
    return this._accountName;
  }

  set accountName(value) {
    if (typeof value !== "string") {
      throw new TypeError("Account name must be a string.");
    }
    this._accountName = value.trim();
  }

  get accountBalance() {
    return this._accountBalance;
  }

  set accountBalance(value) {
    const numeric = Number(value);
    if (!Number.isFinite(numeric)) {
      throw new RangeError("Account balance must be a valid finite number.");
    }
    this._accountBalance = numeric;
  }

  get accountTransactions() {
    return [...this._accountTransactions];
  }

  set accountTransactions(transactions) {
    if (!Array.isArray(transactions)) {
      throw new TypeError("accountTransactions must be an array of transaction objects.");
    }
    this._accountTransactions = transactions.map((tx) => ({
      type: tx.type === "W" ? "W" : "D",
      amount: Number(tx.amount),
      date: String(tx.date)
    }));
  }

  _formatDateMMDDYYYY(dateInput = new Date()) {
    const dateObj = dateInput instanceof Date ? dateInput : new Date(dateInput);
    if (Number.isNaN(dateObj.getTime())) {
      const now = new Date();
      return `${String(now.getMonth() + 1).padStart(2, "0")}/${String(now.getDate()).padStart(2, "0")}/${now.getFullYear()}`;
    }
    const month = String(dateObj.getMonth() + 1).padStart(2, "0");
    const day = String(dateObj.getDate()).padStart(2, "0");
    const year = dateObj.getFullYear();
    return `${month}/${day}/${year}`;
  }

  _recordTransaction(type, amount, dateStr) {
    this._accountTransactions.push({
      type,
      amount: Number(amount),
      date: dateStr ? String(dateStr) : this._formatDateMMDDYYYY()
    });
  }

  deposit(amount, dateStr) {
    const numericAmount = Number(amount);
    if (
      typeof amount === "boolean" ||
      amount === "" ||
      amount === null ||
      !Number.isFinite(numericAmount) ||
      numericAmount <= 0
    ) {
      return { ok: false, message: "Deposit amount must be a positive number." };
    }

    this._accountBalance += numericAmount;
    this._recordTransaction("D", numericAmount, dateStr);
    return { ok: true, balance: this._accountBalance };
  }

  withdraw(amount, dateStr) {
    const numericAmount = Number(amount);
    if (
      typeof amount === "boolean" ||
      amount === "" ||
      amount === null ||
      !Number.isFinite(numericAmount) ||
      numericAmount <= 0
    ) {
      return { ok: false, message: "Withdrawal amount must be a positive number." };
    }
    if (numericAmount > this._accountBalance) {
      return { ok: false, message: "Insufficient funds for this withdrawal." };
    }

    this._accountBalance -= numericAmount;
    this._recordTransaction("W", numericAmount, dateStr);
    return { ok: true, balance: this._accountBalance };
  }

  balance() {
    return this._accountBalance;
  }

  accountInfo() {
    return [this._accountName, this._accountNumber, this._accountBalance];
  }
}