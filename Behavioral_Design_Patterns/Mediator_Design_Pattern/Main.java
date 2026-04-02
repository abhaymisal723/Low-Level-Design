public class Main{
    public static void main(String[] args) {
        AuctionMediator mediator = new AuctionMediatorImpl();
        Bidder alice = new Bidder("Alice", mediator);
        Bidder bob = new Bidder("Bob", mediator);
        Bidder john = new Bidder("John", mediator);
        mediator.registerBidder(alice);
        mediator.registerBidder(bob);
        mediator.registerBidder(john);
        bob.placeBid(50);
        alice.placeBid(100);
    }
}