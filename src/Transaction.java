import java.security.*;

public class Transaction {
    public String transactionId;   // unique hash of this transaction
    public PublicKey sender;       // sender's public key
    public PublicKey recipient;    // recipient's public key
    public float amount;           // value transferred
    public byte[] signature;       // digital signature — proves sender authorized this

    // Creates a transaction and computes its unique ID
    public Transaction(PublicKey sender, PublicKey recipient, float amount) {
        this.sender = sender;
        this.recipient = recipient;
        this.amount = amount;
        this.transactionId = calculateHash();
    }

    // Generates a hash from sender + recipient + amount (the content to sign)
    public String calculateHash() {
        return StringUtil.applySha256(
            StringUtil.getStringFromKey(sender) +
            StringUtil.getStringFromKey(recipient) +
            Float.toString(amount)
        );
    }

    // Signs the transactionId with sender's private key (ECDSA)
    public void sign(PrivateKey privateKey) {
        try {
            Signature sig = Signature.getInstance("SHA256withECDSA");
            sig.initSign(privateKey);
            sig.update(transactionId.getBytes());
            signature = sig.sign();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // Verifies signature using sender's public key — proves authenticity
    public boolean verify() {
        try {
            Signature sig = Signature.getInstance("SHA256withECDSA");
            sig.initVerify(sender);
            sig.update(transactionId.getBytes());
            return sig.verify(signature);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
