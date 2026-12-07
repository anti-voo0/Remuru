package kb;

import com.sand.server.http.HttpException;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/* JADX INFO: compiled from: NormalSocketFactory.java */
/* JADX INFO: loaded from: classes7.dex */
public class a implements c {
    @Override // kb.c
    public Socket a(ServerSocket serverSocket) throws IOException {
        return serverSocket.accept();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.sand.server.http.HttpException */
    @Override // kb.c
    public ServerSocket b(int i10) throws HttpException {
        try {
            return new ServerSocket(i10);
        } catch (IOException e10) {
            e10.printStackTrace();
            throw new HttpException("createServerSocket: " + e10.getMessage());
        }
    }
}