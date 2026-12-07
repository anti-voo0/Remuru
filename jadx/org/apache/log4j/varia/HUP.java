package org.apache.log4j.varia;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ServerSocket;
import java.net.Socket;
import org.apache.log4j.helpers.LogLog;

/* JADX INFO: compiled from: ExternallyRolledFileAppender.java */
/* JADX INFO: loaded from: classes7.dex */
class HUP extends Thread {
    ExternallyRolledFileAppender er;
    int port;

    HUP(ExternallyRolledFileAppender externallyRolledFileAppender, int i10) {
        this.er = externallyRolledFileAppender;
        this.port = i10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        while (!isInterrupted()) {
            try {
                while (true) {
                    Socket socketAccept = new ServerSocket(this.port).accept();
                    LogLog.debug("Connected to client at " + socketAccept.getInetAddress());
                    new Thread(new HUPNode(socketAccept, this.er), "ExternallyRolledFileAppender-HUP").start();
                }
            } catch (InterruptedIOException e10) {
                Thread.currentThread().interrupt();
                e10.printStackTrace();
            } catch (IOException e11) {
                e11.printStackTrace();
            } catch (RuntimeException e12) {
                e12.printStackTrace();
            }
        }
    }
}