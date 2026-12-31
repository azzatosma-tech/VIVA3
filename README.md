Q6 - Kopitiam Ah Seng loyalty card
2 classes, 9 methods and 1 constructor

Q6 is about a menu where a customer can buy kopi, redeem free drinks, check
their card or exit. Each paid cup costs RM2.80 and earns one stamp.
Every 8 stamps earn one free drink.

KopitiamApp handles the menu (2 methods)

- main() asks for the customer's name and creates one card. I created
  it before the menu loop so it keeps the stamps between orders.
  The menu repeats until the customer chooses 4.
- readNumber() reads a whole number. If someone types a word, it returns
  0 so the program can show an error and keep going.

LoyaltyCard keeps track of purchases and rewards (7 methods)

The LoyaltyCard constructor saves the customer's name and starts all
balances at zero.

- getOwnerName() returns the customer's name.
- getStamps() returns the stamps left on the card.
- getFreeDrinks() returns how many free drinks are available.
- getTotalSpent() returns how much the customer has paid so far.
- buyDrinks() accepts 1 to 20 cups, adds the cost and stamps, then
  gives one free drink for every 8 stamps.
- redeem() checks that the customer asks for at least one free drink
  and has enough. It deducts only the drinks they use.
- showCard() prints the name, eight stamp slots, free drinks and total
  spent. [X] means filled and [ ] means empty.

If I buy 5 cups and then 12 more, I've paid RM47.60 and earned 17 stamps.
I used a while loop so the card can fill twice in one order. It takes
away 8 stamps twice, leaving 2 free drinks and 1 stamp.
