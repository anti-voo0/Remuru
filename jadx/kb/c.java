package kb;

import com.sand.server.http.HttpException;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/* JADX INFO: compiled from: SocketFactory.java */
/* JADX INFO: loaded from: classes7.dex */
public interface c {
    Socket a(ServerSocket serverSocket) throws IOException;

    ServerSocket b(int i10) throws HttpException;
}