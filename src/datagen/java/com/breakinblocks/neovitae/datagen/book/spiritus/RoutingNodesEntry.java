package com.breakinblocks.neovitae.datagen.book.spiritus;

import com.klikli_dev.modonomicon.api.datagen.CategoryProviderBase;
import com.klikli_dev.modonomicon.api.datagen.EntryBackground;
import com.klikli_dev.modonomicon.api.datagen.EntryProvider;
import com.klikli_dev.modonomicon.api.datagen.book.BookIconModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookImagePageModel;
import com.klikli_dev.modonomicon.api.datagen.book.page.BookTextPageModel;
import com.breakinblocks.neovitae.NeoVitae;
import com.breakinblocks.neovitae.common.block.NVBlocks;
import com.klikli_dev.modonomicon.client.gui.book.theme.GuiSprite;
import net.minecraft.resources.Identifier;

public class RoutingNodesEntry extends EntryProvider {

    public RoutingNodesEntry(CategoryProviderBase parent) {
        super(parent);
    }

    @Override
    protected void generatePages() {
        this.page("intro", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Routing Nodes");
        this.pageText("Place a Master Routing Node near the machines you want to connect. Add an Input Routing Node at the "
                + "source and an Output Routing Node at the destination.");

        this.page("components", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Each routing network has a single Master. Other nodes reach it directly or through linked nodes. They can"
                + " transfer resources to adjacent blocks with compatible storage.");

        this.page("master_recipe", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Master Routing Node");
        this.pageText("Open the Master to see its nodes, install [#](8B0000)Stack[#]() or [#](8B0000)Speed[#]() Upgrades and set"
                + " the FE transfer limit.");

        this.page("master_energy", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Energy Throttle");
        this.pageText("The Energy field is in FE per tick. Its default is [#](8B0000)500 FE/t[#](). [#](8B0000)Stack "
                + "Upgrades[#]() raise the available throughput. The network respects the lower of your setting and its "
                + "transfer capacity.");

        this.page("master_energy2", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Lower the Energy setting to leave power for other machines. Changing it leaves item and fluid throughput "
                + "alone.");

        this.page("energy_image", () -> BookImagePageModel.create()
                .withImages(Identifier.fromNamespaceAndPath(NeoVitae.MODID, "images/entries/routing/energy_network.png"))
                .withTitle("Moving Forge Energy")
                .withBorder(true)
                .withText(this.context().pageText()));
        this.pageText("A routing network carrying [#](8B0000)Forge Energy[#]() between its nodes.");

        this.page("other_nodes", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Put a Routing Conduit between nodes that are too far apart. Each link spans up to 16 blocks. Inputs draw "
                + "resources from machines and outputs deliver them.");

        this.page("node_recipe", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Routing Conduit");
        this.pageText("A Routing Conduit extends the network. Use Input or Output Nodes where it needs to interact with a "
                + "machine.");

        this.page("io_recipes", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Input & Output Routing Nodes");
        this.pageText("Place the input beside the source inventory and the output beside the destination.");

        this.page("filters", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Open each node and enable the face touching the machine. Faces start [#](8B0000)disabled[#](). Each face "
                + "has its own item and fluid filters.");

        this.page("gui_directions", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Select Down, Up, North, South, West or East to edit that side. The block icons help you identify the "
                + "adjacent inventory.");

        this.page("gui_filter", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("[#](8B0000)Enable[#]() the side, choose a resource tab and set the filter mode. The center grid holds "
                + "ghost entries. Raise a side's priority if it should be served before other sides.");

        this.page("gui_items", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("On the [#](8B0000)Items[#]() tab, click an item into a ghost slot to copy it. Right-click to clear it. A "
                + "whitelist allows listed items and an empty whitelist allows none. A blacklist blocks listed items and an "
                + "empty blacklist allows all.");

        this.page("gui_fluids", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("On the [#](8B0000)Fluids[#]() tab, click a filled container into the grid to copy its fluid. "
                + "[#](4A0080)Auto-Match[#]() uses fluid already in the adjacent tank. Use a whitelist when you want to "
                + "specify the fluid for an empty destination.");

        this.page("keep_amounts", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Keeping a Reserve");
        this.pageText("[#](8B0000)Scroll[#]() over a whitelist entry to set its amount. On an output this is a "
                + "[#](8B0000)target[#](). On an input it's a [#](8B0000)reserve[#]() to leave behind. Zero removes the "
                + "limit. Fluids use mB.");

        this.page("spiritus_channel", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Spiritus Channel");
        this.pageText("On the [#](8B0000)Spiritus[#]() tab of an Output or Omni Routing Node, select an [#](8B0000)Aspect[#]() "
                + "and a [#](8B0000)Keep[#]() amount. The node draws from linked Accumulators to top up its own chunk. It "
                + "needs no adjacent tank. Choose Off or set [#](8B0000)Keep[#]() to zero to stop.");

        this.page("auto_bind", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Instinctive Binding");
        this.pageText("Place a node within [#](8B0000)16 blocks[#]() of the Master or an already-linked node for an automatic "
                + "connection. It looks for a Master first. A violet link confirms the connection.");

        this.page("chain_binding", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("The Node Router");
        this.pageText("For manual links, use a [#](8B0000)Node Router[#]() on a node, then another within 16 blocks. A selected "
                + "Master stays selected for additional links. Between ordinary nodes the selection [#](8B0000)advances[#]()"
                + " along the chain.");

        this.page("setup", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("If nothing moves, check that both endpoints have a path to the same Master, that their machine faces are "
                + "[#](2E8B57)enabled[#](), and that their filters allow the resource.");

        this.page("network_image", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("A chain of conduits can connect an endpoint to the Master without a direct link.");

        this.page("unloaded_conduits", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Reach Beyond the Loaded");
        this.pageText("Keep the [#](8B0000)Master[#]() and the endpoints you're using loaded. The [#](8B0000)Master[#]() "
                + "remembers the links through intervening chunks. Breaking a conduit changes the route.");

        this.page("self_healing", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Self-Mending Networks");
        this.pageText("Once per minute the Master checks the loaded part of its network for missing nodes. A node moved to new "
                + "coordinates discards its old binding and looks for a new connection.");

        this.page("emergency_rescan", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("After a world edit, an administrator can use [#](8B0000)/neovitae routing rescan[#]() near the affected "
                + "Master to rebuild its links from the nodes in loaded chunks.");

        this.page("fluid_energy", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Fluid & Energy Routing");
        this.pageText("On an [#](2E8B57)enabled[#]() face, the [#](8B0000)Energy[#]() tab switches FE transfer on or off "
                + "separately. Item and fluid filters still control their own channels.");

        this.page("fluid_energy2", () -> BookTextPageModel.create()
                .withText(this.context().pageText()));
        this.pageText("Stack Upgrades raise the transfer caps for items, fluids and FE. Use the priority setting to choose which"
                + " sides are served first.");

        this.page("fluid_bottleneck", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Why Fluid Input Slows Down");
        this.pageText("Pipes deliver EV into the altar's input buffer. By default it holds 1,000 mB and transfers 20 mB into the"
                + " basin once a second. A faster router can't fill a buffer that's already full.");

        this.page("fluid_runes", () -> BookTextPageModel.create()
                .withTitle(this.context().pageTitle())
                .withText(this.context().pageText()));
        this.pageTitle("Improving Altar Flow");
        this.pageText("Displacement Runes raise the amount transferred per pulse. Acceleration Runes shorten the interval. "
                + "Capacity Runes increase storage. If the buffer stays full, upgrade the altar before adding router "
                + "throughput.");
    }

    @Override
    protected String entryName() {
        return "Routing Nodes";
    }

    @Override
    protected String entryDescription() {
        return "Move items, fluids, FE and Spiritus between your machines.";
    }

    @Override
    protected GuiSprite entryBackground() {
        return EntryBackground.DEFAULT;
    }

    @Override
    protected BookIconModel entryIcon() {
        return BookIconModel.create(NVBlocks.MASTER_ROUTING_NODE.asItem());
    }

    @Override
    protected String entryId() {
        return "routing_nodes";
    }
}
