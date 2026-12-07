package r9;

import com.google.gson.annotations.SerializedName;
import com.sand.common.Jsonable;

/* JADX INFO: compiled from: CheckLoginResult.java */
/* JADX INFO: loaded from: classes6.dex */
public class a extends Jsonable {
    public static final int LOGIN_RESULT_FAIL = 0;

    @Deprecated
    public static final int LOGIN_RESULT_FREEZE = 2;
    public static final int LOGIN_RESULT_SUCCESS = 1;
    public String ak;
    public int appver;
    public boolean beta;

    @SerializedName("hascount")
    public boolean binded;
    public int crypto;
    public String dk;
    public String ext_sd;
    public String ip;
    public int left_count;
    public long left_time;
    public int pass;
    public String permission_exception;
    public int port;
    public String protocol;
    public String publicKey;
    public String sdklevel;
    public int socket_port;
    public int ssl_port;

    @SerializedName("7bb")
    public String token;
    public String unique_id;
    public String uri;
    public boolean usewifi;
    public int wss_port;
}