import java.util.*;

public class AuctionMediatorImpl implements AuctionMediator {
    List<Bidder> bidders = new ArrayList<>();
    @Override
    public void registerBidder(Bidder bidder) {
        bidders.add(bidder);
    }
    @Override
    public void placeBid(Bidder bidder, int amount) {
        System.out.println(bidder.getName() + " has placed a bid of " + amount);
        for(Bidder b : bidders) {
            if (b != bidder) b.receiveBid(bidder, amount);
        }
    }
}