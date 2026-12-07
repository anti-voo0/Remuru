package org.apache.log4j.net;

import android.support.v4.media.d;
import java.io.File;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Hashtable;
import org.apache.log4j.Hierarchy;
import org.apache.log4j.Level;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.apache.log4j.spi.LoggerRepository;
import org.apache.log4j.spi.RootLogger;

/* JADX INFO: loaded from: classes7.dex */
public class SocketServer {
    static String CONFIG_FILE_EXT = ".lcf";
    static String GENERIC = "generic";
    static Logger cat = Logger.getLogger(SocketServer.class);
    static int port;
    static SocketServer server;
    File dir;
    LoggerRepository genericHierarchy;
    Hashtable hierarchyMap = new Hashtable(11);

    public SocketServer(File file) {
        this.dir = file;
    }

    static void init(String str, String str2, String str3) throws Throwable {
        try {
            port = Integer.parseInt(str);
        } catch (NumberFormatException e10) {
            e10.printStackTrace();
            usage("Could not interpret port number [" + str + "].");
        }
        PropertyConfigurator.configure(str2);
        File file = new File(str3);
        if (!file.isDirectory()) {
            usage(d.a("[", str3, "] is not a directory."));
        }
        server = new SocketServer(file);
    }

    public static void main(String[] strArr) throws Throwable {
        if (strArr.length == 3) {
            init(strArr[0], strArr[1], strArr[2]);
        } else {
            usage("Wrong number of arguments.");
        }
        try {
            cat.info("Listening on port " + port);
            ServerSocket serverSocket = new ServerSocket(port);
            while (true) {
                cat.info("Waiting to accept a new client.");
                Socket socketAccept = serverSocket.accept();
                InetAddress inetAddress = socketAccept.getInetAddress();
                cat.info("Connected to client at " + inetAddress);
                LoggerRepository loggerRepositoryConfigureHierarchy = (LoggerRepository) server.hierarchyMap.get(inetAddress);
                if (loggerRepositoryConfigureHierarchy == null) {
                    loggerRepositoryConfigureHierarchy = server.configureHierarchy(inetAddress);
                }
                cat.info("Starting new socket node.");
                new Thread(new SocketNode(socketAccept, loggerRepositoryConfigureHierarchy)).start();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    static void usage(String str) {
        System.err.println(str);
        System.err.println("Usage: java " + SocketServer.class.getName() + " port configFile directory");
        System.exit(1);
    }

    LoggerRepository configureHierarchy(InetAddress inetAddress) throws Throwable {
        cat.info("Locating configuration file for " + inetAddress);
        String string = inetAddress.toString();
        int iIndexOf = string.indexOf("/");
        if (iIndexOf == -1) {
            cat.warn("Could not parse the inetAddress [" + inetAddress + "]. Using default hierarchy.");
            return genericHierarchy();
        }
        String strSubstring = string.substring(0, iIndexOf);
        File file = new File(this.dir, String.valueOf(strSubstring) + CONFIG_FILE_EXT);
        if (file.exists()) {
            Hierarchy hierarchy = new Hierarchy(new RootLogger(Level.DEBUG));
            this.hierarchyMap.put(inetAddress, hierarchy);
            new PropertyConfigurator().doConfigure(file.getAbsolutePath(), hierarchy);
            return hierarchy;
        }
        cat.warn("Could not find config file [" + file + "].");
        return genericHierarchy();
    }

    LoggerRepository genericHierarchy() throws Throwable {
        if (this.genericHierarchy == null) {
            File file = new File(this.dir, String.valueOf(GENERIC) + CONFIG_FILE_EXT);
            if (file.exists()) {
                this.genericHierarchy = new Hierarchy(new RootLogger(Level.DEBUG));
                new PropertyConfigurator().doConfigure(file.getAbsolutePath(), this.genericHierarchy);
            } else {
                cat.warn("Could not find config file [" + file + "]. Will use the default hierarchy.");
                this.genericHierarchy = LogManager.getLoggerRepository();
            }
        }
        return this.genericHierarchy;
    }
}