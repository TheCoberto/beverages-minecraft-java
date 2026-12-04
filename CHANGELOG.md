# Changelog

## 1.3.2
- Default money prices cut to match the rest of the economy (classes now give Haste, Speed, Night Vision and Fire Resistance for free, and the Server Shop sells the same potions for about $10). Haste Potion $5,000 -> $500 (strong $600, long $900); Soda $150/$200/$250; Coffee $100/$150/$175; Iced Tea $75/$100/$150; Apple Cider $50/$50/$100; Hot Cocoa $100; Glow Berry Juice $250; Sweet Berry Smoothie $50. Prices an operator set on a machine are kept.

## 1.3.1
- Drinks that cost $1,000 or more now ask first: clicking one opens a Buy / Cancel screen, so a misclick can't spend thousands. Cheaper drinks, and drinks paid with items, still buy in one click. If the price goes up while the screen is open, nothing is charged.

## 1.3.0
- New `BeveragePurchaseEvent`, fired after a player pays a machine (player, drink, machine, location, currency, price). Coberto's Utilities 1.23.0 uses it to track spending.

## 1.2.3
- Fixed: placed machines flickered (z-fighting) from far away on Java and up close on Bedrock. Their model is now 3% bigger than the block (was 0.2%). Machines placed before this were resized on the server by command.

## 1.2.2
- Machines face whoever places them. `/beverages face` turns one in place.

## 1.2.1
- Placed machines show their resource pack model, and a machine's name floats above it while you look at it.
- Settings: click a drink or the default amount and type the price in chat. The settings menu shows drink names.
- New machines charge Money, with a suggested price for each drink.

## 1.0.0
- First Paper version of the Bedrock Beverages add-on: eight brewed and crafted drinks with Strong and Extended versions, the Mug, the Soda Vending Machine and the Beverage Fountain (prices in an item, Vault Money or free).
- Items have custom model data for the optional server resource pack.
