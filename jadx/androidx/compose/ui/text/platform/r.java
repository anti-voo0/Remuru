package androidx.compose.ui.text.platform;

import android.content.Context;
import android.graphics.Typeface;
import android.util.TypedValue;
import androidx.collection.m3;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.text.font.m1;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidFontListTypeface.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/text/platform/r;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/compose/ui/text/font/x;", "font", "", "a", "(Landroid/content/Context;Landroidx/compose/ui/text/font/x;)Ljava/lang/String;", "Landroid/graphics/Typeface;", "b", "(Landroid/content/Context;Landroidx/compose/ui/text/font/x;)Landroid/graphics/Typeface;", "Landroidx/collection/m3;", "Landroidx/collection/m3;", "cache", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@Deprecated(message = "Duplicate cache")
@SourceDebugExtension({"SMAP\nAndroidFontListTypeface.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidFontListTypeface.android.kt\nandroidx/compose/ui/text/platform/AndroidTypefaceCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SieveCache.kt\nandroidx/collection/SieveCache\n*L\n1#1,175:1\n1#2:176\n251#3,2:177\n*S KotlinDebug\n*F\n+ 1 AndroidFontListTypeface.android.kt\nandroidx/compose/ui/text/platform/AndroidTypefaceCache\n*L\n143#1:177,2\n*E\n"})
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final r f36955a = new r();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final m3<String, Typeface> f36956b = new m3<>(16, 16, null, null, null, 28, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f36957c = 8;

    private r() {
    }

    private final String a(Context context, androidx.compose.ui.text.font.x xVar) {
        if (!(xVar instanceof m1)) {
            if (xVar instanceof androidx.compose.ui.text.font.k) {
                return ((androidx.compose.ui.text.font.k) xVar).g();
            }
            throw new IllegalArgumentException("Unknown font type: " + xVar);
        }
        TypedValue typedValue = new TypedValue();
        context.getResources().getValue(((m1) xVar).i(), typedValue, true);
        CharSequence charSequence = typedValue.string;
        String string = charSequence != null ? charSequence.toString() : null;
        Intrinsics.m(string);
        return "res:".concat(string);
    }

    @qd.l
    public final Typeface b(@qd.l Context context, @qd.l androidx.compose.ui.text.font.x xVar) {
        Typeface typefaceA;
        Typeface typeface;
        String strA = a(context, xVar);
        if (strA != null && (typeface = (Typeface) f36956b.v(strA)) != null) {
            return typeface;
        }
        if (xVar instanceof m1) {
            typefaceA = k.f36941a.a(context, ((m1) xVar).i());
        } else {
            if (!(xVar instanceof androidx.compose.ui.text.font.d)) {
                throw new IllegalArgumentException("Unknown font type: " + xVar);
            }
            androidx.compose.ui.text.font.d dVar = (androidx.compose.ui.text.font.d) xVar;
            typefaceA = dVar.a().a(context, dVar);
        }
        if (typefaceA != null) {
            if (strA != null) {
                f36956b.Z(strA, typefaceA);
            }
            return typefaceA;
        }
        throw new IllegalArgumentException("Unable to load font " + xVar);
    }
}