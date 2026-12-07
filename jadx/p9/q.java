package p9;

/* JADX INFO: compiled from: NotificationEvent.java */
/* JADX INFO: loaded from: classes6.dex */
public class q extends a {
    public String apkid;
    public String appinfo;
    public String chatid;
    public String content;
    public String icon;
    public String icon_md5;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    public String f118132id;
    public long nid;
    public String progress;
    public String sbn_key;
    public Long time;
    public String title;
    public boolean is_clearable = false;
    public boolean is_clickable = false;
    public String[] actionTitles = null;
    public boolean quick_reply = false;

    @Override // p9.a
    public String name() {
        return "notification";
    }
}