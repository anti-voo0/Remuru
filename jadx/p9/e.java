package p9;

import com.sand.common.Jsonable;

/* JADX INFO: compiled from: CameraDestroyEvent.java */
/* JADX INFO: loaded from: classes6.dex */
public class e extends a {
    public e() {
        ((Jsonable) this).msg = "close";
    }

    @Override // p9.a
    public String name() {
        return "camera_destroy";
    }
}