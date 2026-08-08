<!-- PAYMENT RELEASED -->

<div class="step">

    <div class="step-icon">₹</div>

    <div class="step-info">

        <h4>Payment Released</h4>

        <p>
            Fill your bank account details to receive the approved claim amount.
        </p>

        <button
            type="button"
            class="payment-btn"
            onclick="showBankForm()">
            Fill Bank Account Details
        </button>

        <!-- BANK ACCOUNT FORM -->

        <div id="paymentBankForm" class="payment-bank-form">

            <h4>🏦 Bank Account Details</h4>

            <div class="form-group">

                <label>Account Holder Name</label>

                <input
                    type="text"
                    id="paymentAccountHolder"
                    placeholder="Enter account holder name"
                >

            </div>

            <div class="form-group">

                <label>Bank Name</label>

                <input
                    type="text"
                    id="paymentBankName"
                    placeholder="Enter bank name"
                >

            </div>

            <div class="form-group">

                <label>Account Number</label>

                <input
                    type="text"
                    id="paymentAccountNumber"
                    placeholder="Enter account number"
                    inputmode="numeric"
                >

            </div>

            <div class="form-group">

                <label>IFSC Code</label>

                <input
                    type="text"
                    id="paymentIFSC"
                    placeholder="Example: SBIN0001234"
                    style="text-transform:uppercase;"
                >

            </div>

            <div class="form-group">

                <label>Branch Name</label>

                <input
                    type="text"
                    id="paymentBranch"
                    placeholder="Enter branch name"
                >

            </div>

            <button
                type="button"
                class="btn"
                onclick="saveBankDetails()">
                Save Bank Details
            </button>

        </div>

        <span
            id="paymentStatus"
            class="status-badge"
            style="display:none;">
            Bank Details Saved ✓
        </span>

    </div>

</div>
/* ---------- PAYMENT RELEASED BANK FORM ---------- */

.payment-btn {
    margin-top: 10px;
    padding: 9px 14px;
    border: none;
    border-radius: 7px;
    background: #1685c7;
    color: white;
    cursor: pointer;
    font-size: 12px;
    transition: .3s;
}

.payment-btn:hover {
    background: #0f6da7;
    transform: translateY(-2px);
}

.payment-bank-form {
    display: none;
    margin-top: 15px;
    padding: 18px;
    background: #f8fbff;
    border: 1px solid #dbeaf5;
    border-radius: 12px;
}

.payment-bank-form h4 {
    margin-bottom: 15px;
    color: #123b5d;
}

.payment-bank-form .form-group {
    margin-bottom: 12px;
}

.payment-bank-form input {
    width: 100%;
    padding: 10px;
    border: 1px solid #dbe5ef;
    border-radius: 7px;
    outline: none;
}

.payment-bank-form input:focus {
    border-color: #1685c7;
    box-shadow: 0 0 0 3px rgba(22,133,199,.1);
}

.payment-bank-form .btn {
    margin-top: 5px;
    padding: 10px 15px;
    font-size: 13px;
}
/* ---------- PAYMENT BANK DETAILS ---------- */

function showBankForm() {

    const bankForm =
        document.getElementById("paymentBankForm");

    bankForm.style.display = "block";

}


/* ---------- SAVE BANK DETAILS ---------- */

function saveBankDetails() {

    const accountHolder =
        document.getElementById("paymentAccountHolder").value.trim();

    const bankName =
        document.getElementById("paymentBankName").value.trim();

    const accountNumber =
        document.getElementById("paymentAccountNumber").value.trim();

    const ifsc =
        document.getElementById("paymentIFSC").value.trim();

    const branch =
        document.getElementById("paymentBranch").value.trim();


    if (
        accountHolder === "" ||
        bankName === "" ||
        accountNumber === "" ||
        ifsc === "" ||
        branch === ""
    ) {

        alert("Please fill all bank account details.");

        return;
    }


    document.getElementById("paymentBankForm")
        .style.display = "none";


    document.getElementById("paymentStatus")
        .style.display = "inline-block";


    alert("Bank account details saved successfully!");
}
