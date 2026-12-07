package coil3.decode;

import kotlin.Metadata;
import okio.s0;

/* JADX INFO: compiled from: ImageSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\u0013J\u000f\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0004\b\u0006\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u0082\u0001\u0002\u0014\u0015ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0016À\u0006\u0001"}, d2 = {"Lcoil3/decode/u;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Lokio/n;", "source", "()Lokio/n;", "i1", "Lokio/s0;", "file", "()Lokio/s0;", "s2", "Lokio/v;", "X", "()Lokio/v;", "fileSystem", "Lcoil3/decode/u$a;", "getMetadata", "()Lcoil3/decode/u$a;", "metadata", "a", "Lcoil3/decode/t;", "Lcoil3/decode/x;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface u extends AutoCloseable {

    /* JADX INFO: compiled from: ImageSource.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcoil3/decode/u$a;", "", "<init>", "()V", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class a {
    }

    @qd.l
    okio.v X();

    @qd.l
    s0 file();

    @qd.m
    a getMetadata();

    @qd.m
    okio.n i1();

    @qd.m
    s0 s2();

    @qd.l
    okio.n source();
}