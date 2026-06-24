import java.util.Date;
import java.util.List;

public class Block {
    public String hash;                // digital signature of this block
    public String previousHash;        // links to previous block's hash
    public List<Transaction> transactions;  // transactions in this block
    public long timestamp;             // when block was created
    public int nonce;                  // counter for proof-of-work mining

    public Block(List<Transaction> transactions, String previousHash) {
        this.transactions = transactions;
        this.previousHash = previousHash;
        this.timestamp = new Date().getTime();
        this.hash = calculateHash();
    }

    // Recalculates hash from previousHash + timestamp + nonce + transactions
    public String calculateHash() {
        String txs = "";
        for (Transaction t : transactions) {
            txs += t.transactionId;
        }
        return StringUtil.applySha256(
            previousHash +
            Long.toString(timestamp) +
            Integer.toString(nonce) +
            txs
        );
    }

    // Mines block: increments nonce until hash starts with 'difficulty' zeros
    public void mineBlock(int difficulty) {
        String target = new String(new char[difficulty]).replace('\0', '0');
        while (!hash.substring(0, difficulty).equals(target)) {
            nonce++;
            hash = calculateHash();
        }
        System.out.println("Block mined! nonce: " + nonce + " hash: " + hash);
    }
}
