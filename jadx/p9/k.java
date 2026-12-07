package p9;

/* JADX INFO: compiled from: FlashUploadResponseEvent.java */
/* JADX INFO: loaded from: classes6.dex */
public class k extends a {
    public String apkid;
    public String request_id;
    public int result;
    public String save_path;

    public k(String request_id, String apkid, int result, String save_path) {
        this.request_id = request_id;
        this.apkid = apkid;
        this.result = result;
        this.save_path = save_path;
    }

    @Override // p9.a
    public String name() {
        return "flash_upload_response";
    }
}