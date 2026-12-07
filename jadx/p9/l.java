package p9;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.sand.airdroidkid.common.servers.event.beans.KidNoticeDataRefreshMsg;
import com.sand.common.Jsonable;

/* JADX INFO: compiled from: GoPushMsgDatasWrapper.java */
/* JADX INFO: loaded from: classes6.dex */
public class l extends Jsonable {
    private static l sGoPushMsgDatasWrapper;
    private Gson mGson;

    public static l getInstance() {
        if (sGoPushMsgDatasWrapper == null) {
            sGoPushMsgDatasWrapper = new l();
        }
        return sGoPushMsgDatasWrapper;
    }

    public String createGoPushMsgFromBody(String deviceid, String ptype, String body, String etype, String pkey, String bussID, String versionCode) {
        try {
            return (TextUtils.equals(etype, "0") ? "{\"from\":\"phone\",\"ver\":\"[VER]\",\"deviceid\":\"[DID]\",\"ptype\":\"[TYPE]\",\"bid\":\"[BID]\",\"etype\":\"[ETYPE]\",\"pkey\":\"[PKEY]\",\"body\":[BODY]}" : "{\"from\":\"phone\",\"ver\":\"[VER]\",\"deviceid\":\"[DID]\",\"ptype\":\"[TYPE]\",\"bid\":\"[BID]\",\"etype\":\"[ETYPE]\",\"pkey\":\"[PKEY]\",\"body\":\"[BODY]\"}").replace("[DID]", deviceid).replace("[VER]", versionCode + "").replace("[TYPE]", ptype).replace("[BID]", bussID).replace("[ETYPE]", etype).replace("[PKEY]", pkey).replace("[BODY]", body);
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    public String getAirMirrorUnsupportBody(boolean isNewAirMirror, int screencap, int suinput) {
        return "{\"pid\":[PID],\"uri\":\"/cfunc/airmirror_unsupport/\",\"new\":\"[NEW]\",\"screencap\":\"[SCREENCAP]\",\"suinput\":\"[SUINPUT]\",\"rominfo\":\"[ROMINFO]\"}".replace("[PID]", "" + System.currentTimeMillis()).replace("[NEW]", "" + isNewAirMirror).replace("[SCREENCAP]", "" + screencap).replace("[SUINPUT]", "" + suinput).replace("[ROMINFO]", Build.DISPLAY);
    }

    public String getBindStateChangedPacket(String deviceId) {
        return "{\"pid\":[PID],\"uri\":\"/bind_state/changed/\"}".replace("[PID]", "" + System.currentTimeMillis());
    }

    public String getKidNoticeDataRefresh(Context context, String channelId, String parentDeviceId, int afterIdOrder, int beforeIdOrder, long afterTime, long beforeTime) {
        KidNoticeDataRefreshMsg kidNoticeDataRefreshMsg = new KidNoticeDataRefreshMsg();
        kidNoticeDataRefreshMsg.channel_id = channelId;
        kidNoticeDataRefreshMsg.p_device_id = parentDeviceId;
        kidNoticeDataRefreshMsg.setP_device_type(com.sand.airdroidkid.common.d.b(context));
        kidNoticeDataRefreshMsg.setAfter_id_order(afterIdOrder);
        kidNoticeDataRefreshMsg.setBefore_id_order(beforeIdOrder);
        kidNoticeDataRefreshMsg.setAfter_time(afterTime);
        kidNoticeDataRefreshMsg.setBefore_time(beforeTime);
        return kidNoticeDataRefreshMsg.toString();
    }

    public String getServerInfo(String accountid) {
        return "{\"msg\":\"{\\\"from\\\":\\\"phone\\\",\\\"deviceid\\\":[DEVICEID],\\\"ptype\\\":\\\"comm_function\\\",\\\"body\\\":{\\\"pid\\\":[PID],\\\"uri\\\":\\\"/cfunc/server_info_request/\\\",\\\"channel_id\\\": [CHANNEL_ID]} }\",\"mid\":[MID],\"gid\":0}".replace("[DEVICEID]", "ip_port_changed").replace("[PID]", (System.currentTimeMillis() / 1000) + "").replace("[CHANNEL_ID]", accountid).replace("[MID]", System.currentTimeMillis() + "");
    }

    public String getServerInfoRequsetPacket(String deviceId) {
        return "{\"pid\":[PID],\"channel_id\":\"[CHANNEL_ID]\",\"uri\":\"/cfunc/server_info_request/\"}".replace("[PID]", "" + System.currentTimeMillis()).replace("[CHANNEL_ID]", deviceId);
    }

    public String getUpdateDeviceNameInfo(String accountid) {
        return "{\"msg\":\"{\\\"from\\\":\\\"phone\\\",\\\"deviceid\\\":[DEVICEID],\\\"ptype\\\":\\\"comm_function\\\",\\\"body\\\":{\\\"pid\\\":[PID],\\\"uri\\\":\\\"/cfunc/update_device_name/\\\",\\\"channel_id\\\": [CHANNEL_ID]} }\",\"mid\":[MID],\"gid\":0}".replace("[DEVICEID]", "ip_port_changed").replace("[PID]", (System.currentTimeMillis() / 1000) + "").replace("[CHANNEL_ID]", accountid).replace("[MID]", System.currentTimeMillis() + "");
    }
}