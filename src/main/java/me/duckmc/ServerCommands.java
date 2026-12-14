package me.duckmc;

import com.google.inject.Inject;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.command.SimpleCommand;
import net.kyori.adventure.text.Component;

@Plugin(
    id = "servercommands",
    name = "ServerCommands",
    version = "1.1.0"
)
public class ServerCommands {

    private final ProxyServer server;

    @Inject
    public ServerCommands(ProxyServer server) {
        this.server = server;
    }

    @Subscribe
    public void onInit(ProxyInitializeEvent event) {
        registerCommand("lobby", "lobby");
        registerCommand("thepit", "thepit");
        registerCommand("eventos", "eventos");
    }

    private void registerCommand(String command, String target) {
        server.getCommandManager().register(
            command,
            new SimpleCommand() {
                @Override
                public void execute(Invocation invocation) {
                    if (!(invocation.source() instanceof Player player)) {
                        return;
                    }

                    var serverInfo = server.getServer(target);

                    if (serverInfo.isEmpty()) {
                        player.sendMessage(
                            Component.text("Servidor indisponível!")
                        );
                        return;
                    }

                    player.createConnectionRequest(serverInfo.get()).connect();
                }
            }
        );
    }
}
