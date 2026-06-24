import java.security.*;
import java.util.List;

public class Wallet {
    public PrivateKey privateKey;  // secret — signs transactions
    public PublicKey publicKey;    // shared — others use this to verify signatures

    // Generates a new EC keypair (same algorithm as Bitcoin)
    public Wallet() {
        try {
            KeyPairGenerator gen = KeyPairGenerator.getInstance("EC");
            gen.initialize(256, new SecureRandom());
            KeyPair pair = gen.generateKeyPair();
            privateKey = pair.getPrivate();
            publicKey = pair.getPublic();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // Loops all blocks, adds received amounts, subtracts sent amounts
    public float getBalance(List<Block> blockchain) {
        float balance = 0;
        byte[] myKey = publicKey.getEncoded();
        for (Block block : blockchain) {
            for (Transaction tx : block.transactions) {
                if (MessageDigest.isEqual(tx.recipient.getEncoded(), myKey))
                    balance += tx.amount;
                if (MessageDigest.isEqual(tx.sender.getEncoded(), myKey))
                    balance -= tx.amount;
            }
        }
        return balance;
    }

    // Creates a Transaction and signs it with this wallet's private key
    public Transaction sendFunds(PublicKey recipient, float amount) {
        Transaction tx = new Transaction(publicKey, recipient, amount);
        tx.sign(privateKey);
        return tx;
    }
}
