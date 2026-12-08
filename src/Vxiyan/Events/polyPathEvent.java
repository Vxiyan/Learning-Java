package Vxiyan.Events;

import Vxiyan.CritClasses.Event;
import Vxiyan.CritClasses.Player;

public class polyPathEvent extends Event {
    public String eventName;

    public polyPathEvent(String evNa) {
        if (evNa == null || evNa.strip().equalsIgnoreCase("")) {
            evNa = "three_tunnels";
        }
        super(evNa, Event.type.POLYPATH);
        this.eventName = evNa;
    }

    // Need to finish the handle method and replace the event lists. Testing required.
    @Override
    public void handle(Player player) {}

    public void debugHandle(Player player) {
        if (eventName.trim().equalsIgnoreCase("three_tunnels")) {
            Object evDa = events.get("three_tunnels");
            System.out.println(evDa.toString().replace("{", "").replace("}", ""));
        }
    }
}