package androidx.emoji2.text;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.os.Trace;
import android.util.SparseArray;
import androidx.annotation.c1;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.x0;
import androidx.core.os.q0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MetadataRepo.java */
/* JADX INFO: loaded from: classes2.dex */
@androidx.annotation.d
@x0(19)
public final class q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f45688e = 1024;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f45689f = "EmojiCompat.MetadataRepo.create";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final androidx.emoji2.text.flatbuffer.o f45690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final char[] f45691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    private final a f45692c = new a(1024);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    private final Typeface f45693d;

    /* JADX INFO: compiled from: MetadataRepo.java */
    @c1({c1.a.LIBRARY})
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseArray<a> f45694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private s f45695b;

        private a() {
            this(1);
        }

        a a(int i10) {
            SparseArray<a> sparseArray = this.f45694a;
            if (sparseArray == null) {
                return null;
            }
            return sparseArray.get(i10);
        }

        final s b() {
            return this.f45695b;
        }

        void c(@o0 s sVar, int i10, int i11) {
            a aVarA = a(sVar.b(i10));
            if (aVarA == null) {
                aVarA = new a();
                this.f45694a.put(sVar.b(i10), aVarA);
            }
            if (i11 > i10) {
                aVarA.c(sVar, i10 + 1, i11);
            } else {
                aVarA.f45695b = sVar;
            }
        }

        a(int i10) {
            this.f45694a = new SparseArray<>(i10);
        }
    }

    private q(@o0 Typeface typeface, @o0 androidx.emoji2.text.flatbuffer.o oVar) {
        this.f45693d = typeface;
        this.f45690a = oVar;
        this.f45691b = new char[oVar.K() * 2];
        a(oVar);
    }

    private void a(androidx.emoji2.text.flatbuffer.o oVar) {
        int iK = oVar.K();
        for (int i10 = 0; i10 < iK; i10++) {
            s sVar = new s(this, i10);
            Character.toChars(sVar.g(), this.f45691b, i10 * 2);
            k(sVar);
        }
    }

    @o0
    public static q b(@o0 AssetManager assetManager, @o0 String str) throws IOException {
        try {
            q0.b("EmojiCompat.MetadataRepo.create");
            q qVar = new q(Typeface.createFromAsset(assetManager, str), p.b(assetManager, str));
            Trace.endSection();
            return qVar;
        } catch (Throwable th) {
            q0.d();
            throw th;
        }
    }

    @c1({c1.a.LIBRARY})
    @o0
    @m1
    public static q c(@o0 Typeface typeface) {
        try {
            q0.b("EmojiCompat.MetadataRepo.create");
            q qVar = new q(typeface, new androidx.emoji2.text.flatbuffer.o());
            Trace.endSection();
            return qVar;
        } catch (Throwable th) {
            q0.d();
            throw th;
        }
    }

    @o0
    public static q d(@o0 Typeface typeface, @o0 InputStream inputStream) throws IOException {
        try {
            q0.b("EmojiCompat.MetadataRepo.create");
            q qVar = new q(typeface, p.c(inputStream));
            Trace.endSection();
            return qVar;
        } catch (Throwable th) {
            q0.d();
            throw th;
        }
    }

    @o0
    public static q e(@o0 Typeface typeface, @o0 ByteBuffer byteBuffer) throws IOException {
        try {
            q0.b("EmojiCompat.MetadataRepo.create");
            q qVar = new q(typeface, p.d(byteBuffer));
            Trace.endSection();
            return qVar;
        } catch (Throwable th) {
            q0.d();
            throw th;
        }
    }

    @c1({c1.a.LIBRARY})
    @o0
    public char[] f() {
        return this.f45691b;
    }

    @c1({c1.a.LIBRARY})
    @o0
    public androidx.emoji2.text.flatbuffer.o g() {
        return this.f45690a;
    }

    @c1({c1.a.LIBRARY})
    int h() {
        return this.f45690a.S();
    }

    @c1({c1.a.LIBRARY})
    @o0
    a i() {
        return this.f45692c;
    }

    @c1({c1.a.LIBRARY})
    @o0
    Typeface j() {
        return this.f45693d;
    }

    @c1({c1.a.LIBRARY})
    @m1
    void k(@o0 s sVar) {
        androidx.core.util.t.m(sVar, "emoji metadata cannot be null");
        androidx.core.util.t.b(sVar.c() > 0, "invalid metadata codepoint length");
        this.f45692c.c(sVar, 0, sVar.c() - 1);
    }
}