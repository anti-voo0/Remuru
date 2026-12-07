package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.ParserException;
import com.google.common.collect.k6;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public class UnrecognizedInputFormatException extends ParserException {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uri f52903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k6<androidx.media3.extractor.w0> f52904d;

    @y5.l(imports = {"com.google.common.collect.ImmutableList"}, replacement = "this(message, uri, ImmutableList.of())")
    @Deprecated
    public UnrecognizedInputFormatException(String str, Uri uri) {
        this(str, uri, k6.I());
    }

    @Override // androidx.media3.common.ParserException, java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        if (this.f52904d.isEmpty()) {
            return message;
        }
        StringBuilder sbA = androidx.camera.core.processing.util.e.a(message, "\nsniff failures: ");
        sbA.append(this.f52904d);
        return sbA.toString();
    }

    public UnrecognizedInputFormatException(String str, Uri uri, List<? extends androidx.media3.extractor.w0> list) {
        super(str, null, false, 1);
        this.f52903c = uri;
        this.f52904d = k6.z(list);
    }
}