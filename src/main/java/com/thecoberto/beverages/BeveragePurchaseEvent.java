package com.thecoberto.beverages;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

/**
 * Fired after a player paid a machine and got their drink. Other plugins (Coberto's Utilities)
 * listen to it to keep track of spending. Informational: it can't be cancelled.
 */
public final class BeveragePurchaseEvent extends Event {
	private static final HandlerList HANDLERS = new HandlerList();

	private final Player player;
	private final String drink, machine, currency;
	private final double price;
	private final Location location;

	BeveragePurchaseEvent(Player player, String drink, String machine, Location location, String currency, double price) {
		this.player = player;
		this.drink = drink;
		this.machine = machine;
		this.location = location;
		this.currency = currency;
		this.price = price;
	}

	public Player getPlayer() { return player; }
	/** The drink's display name, like "Strength Soda". */
	public String getDrink() { return drink; }
	/** The machine's title, like "Beverage Fountain". */
	public String getMachine() { return machine; }
	/** The machine block's location. */
	public Location getLocation() { return location.clone(); }
	/** "money", "item" (paid in items) or "free". */
	public String getCurrency() { return currency; }
	/** Money paid, or the number of items when the currency is "item". */
	public double getPrice() { return price; }

	@Override
	public HandlerList getHandlers() { return HANDLERS; }

	public static HandlerList getHandlerList() { return HANDLERS; }
}
