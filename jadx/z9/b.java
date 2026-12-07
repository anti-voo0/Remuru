package z9;

import com.sand.airdroidkid.database.KidContentDetectAlertDao;
import dagger.internal.e;
import dagger.internal.h;
import dagger.internal.t;
import dagger.internal.w;
import dagger.internal.x;

/* JADX INFO: compiled from: ContentDetectAlertGreenDao_Factory.java */
/* JADX INFO: loaded from: classes6.dex */
@e
@x
@w
public final class b implements h<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t<KidContentDetectAlertDao> f119930a;

    private b(t<KidContentDetectAlertDao> kidContentDetectAlertDaoProvider) {
        this.f119930a = kidContentDetectAlertDaoProvider;
    }

    public static b a(t<KidContentDetectAlertDao> kidContentDetectAlertDaoProvider) {
        return new b(kidContentDetectAlertDaoProvider);
    }

    public static a c(KidContentDetectAlertDao kidContentDetectAlertDao) {
        return new a(kidContentDetectAlertDao);
    }

    @Override // wb.c, sb.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return new a((KidContentDetectAlertDao) this.f119930a.get());
    }
}