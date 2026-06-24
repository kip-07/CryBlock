import java.util.ArrayList;
import java.util.List;
import java.util.Base64;
import com.google.gson.GsonBuilder;

public class NoobChain{
    public static ArrayList<Block> blockchain = new ArrayList<>();
    public static int difficulty = 5;               // number of leading zeros needed
    public static Wallet walletA = new Wallet();     // Alice
    public static Wallet walletB = new Wallet();     // Bob
    public static Wallet walletC = new Wallet();     // Charlie

    public static void main(String[] args) {
        List<Transaction> txs1 = new ArrayList<>();
        txs1.add(walletA.sendFunds(walletB.publicKey, 5));
        blockchain.add(new Block(txs1, "0"));
        System.out.println("Mining block 1...");
        blockchain.get(0).mineBlock(difficulty);

        List<Transaction> txs2 = new ArrayList<>();
        txs2.add(walletB.sendFunds(walletC.publicKey, 2));
        blockchain.add(new Block(txs2, blockchain.get(0).hash));
        System.out.println("Mining block 2...");
        blockchain.get(1).mineBlock(difficulty);

        List<Transaction> txs3 = new ArrayList<>();
        txs3.add(walletC.sendFunds(walletA.publicKey, 1));
        blockchain.add(new Block(txs3, blockchain.get(1).hash));
        System.out.println("Mining block 3...");
        blockchain.get(2).mineBlock(difficulty);

        System.out.println("\nBlockchain valid: " + isChainValid());

        System.out.println("\nBalances:");
        System.out.println("Alice: " + walletA.getBalance(blockchain));
        System.out.println("Bob: " + walletB.getBalance(blockchain));
        System.out.println("Charlie: " + walletC.getBalance(blockchain));

        List<BlockJson> jsonBlocks = new ArrayList<>();
        for (Block b : blockchain) {
            List<TxJson> jsonTxs = new ArrayList<>();
            for (Transaction tx : b.transactions) {
                jsonTxs.add(new TxJson(
                    tx.transactionId,
                    StringUtil.getStringFromKey(tx.sender),
                    StringUtil.getStringFromKey(tx.recipient),
                    tx.amount,
                    Base64.getEncoder().encodeToString(tx.signature)
                ));
            }
            jsonBlocks.add(new BlockJson(b.hash, b.previousHash, jsonTxs, b.timestamp, b.nonce));
        }
        String json = new GsonBuilder()
            .setPrettyPrinting().create().toJson(jsonBlocks);
        System.out.println("\n" + json);
    }

    // JSON-safe DTOs to avoid Gson reflecting into JDK modules
    static class BlockJson {
        String hash; String previousHash; List<TxJson> transactions;
        long timestamp; int nonce;
        BlockJson(String h, String p, List<TxJson> t, long ts, int n) {
            hash = h; previousHash = p; transactions = t;
            timestamp = ts; nonce = n;
        }
    }

    static class TxJson {
        String transactionId; String sender; String recipient;
        float amount; String signature;
        TxJson(String id, String s, String r, float a, String sig) {
            transactionId = id; sender = s; recipient = r;
            amount = a; signature = sig;
        }
    }

    // Checks block hashes, chain links, and transaction signatures
    public static Boolean isChainValid(){
        Block current, previous;
        for (int i = 0; i < blockchain.size(); i++) {
            current = blockchain.get(i);

            // 1. Verify block hash wasn't tampered with
            if (!current.hash.equals(current.calculateHash())) {
                System.out.println("Current hash mismatch at block " + i);
                return false;
            }

            // 2. Verify chain link (skip genesis block which has no previous)
            if (i > 0) {
                previous = blockchain.get(i - 1);
                if (!current.previousHash.equals(previous.hash)) {
                    System.out.println("Previous hash mismatch at block " + i);
                    return false;
                }
            }

            // 3. Verify every transaction's digital signature
            for (Transaction tx : current.transactions) {
                if (!tx.verify()) {
                    System.out.println("Invalid signature in block " + i);
                    return false;
                }
            }
        }
        return true;
    }
}
