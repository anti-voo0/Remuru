package androidx.compose.ui.text.android;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.DrawFilter;
import android.graphics.Matrix;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Picture;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.RenderNode;
import android.graphics.fonts.Font;
import android.graphics.text.MeasuredText;
import androidx.compose.foundation.v6;
import androidx.compose.ui.graphics.d2;
import androidx.compose.ui.graphics.e2;
import kotlin.Deprecated;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextAndroidCanvas.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0015\n\u0002\b\r\n\u0002\u0010\u0014\n\u0002\b\f\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0019\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\r\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0017\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\b\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0005H\u0086\b¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001f\u0010\u0019J\u000f\u0010 \u001a\u00020\u0017H\u0016¢\u0006\u0004\b \u0010\u0019J\u000f\u0010!\u001a\u00020\u0017H\u0016¢\u0006\u0004\b!\u0010\u0019J+\u0010&\u001a\u00020\u00172\b\u0010\u000b\u001a\u0004\u0018\u00010\"2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010%\u001a\u00020\u0017H\u0017¢\u0006\u0004\b&\u0010'J#\u0010&\u001a\u00020\u00172\b\u0010\u000b\u001a\u0004\u0018\u00010\"2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b&\u0010(JA\u0010&\u001a\u00020\u00172\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020)2\u0006\u0010-\u001a\u00020)2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010%\u001a\u00020\u0017H\u0017¢\u0006\u0004\b&\u0010.J9\u0010&\u001a\u00020\u00172\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020)2\u0006\u0010-\u001a\u00020)2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b&\u0010/J)\u00101\u001a\u00020\u00172\b\u0010\u000b\u001a\u0004\u0018\u00010\"2\u0006\u00100\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u0017H\u0017¢\u0006\u0004\b1\u00102J!\u00101\u001a\u00020\u00172\b\u0010\u000b\u001a\u0004\u0018\u00010\"2\u0006\u00100\u001a\u00020\u0017H\u0016¢\u0006\u0004\b1\u00103J?\u00101\u001a\u00020\u00172\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020)2\u0006\u0010-\u001a\u00020)2\u0006\u00100\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u0017H\u0017¢\u0006\u0004\b1\u00104J7\u00101\u001a\u00020\u00172\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020)2\u0006\u0010-\u001a\u00020)2\u0006\u00100\u001a\u00020\u0017H\u0016¢\u0006\u0004\b1\u00105J\u000f\u00106\u001a\u00020\u0006H\u0016¢\u0006\u0004\b6\u0010\u0003J\u000f\u00107\u001a\u00020\u0017H\u0016¢\u0006\u0004\b7\u0010\u0019J\u0017\u00109\u001a\u00020\u00062\u0006\u00108\u001a\u00020\u0017H\u0016¢\u0006\u0004\b9\u0010\u001eJ\u001f\u0010<\u001a\u00020\u00062\u0006\u0010:\u001a\u00020)2\u0006\u0010;\u001a\u00020)H\u0016¢\u0006\u0004\b<\u0010=J\u001f\u0010@\u001a\u00020\u00062\u0006\u0010>\u001a\u00020)2\u0006\u0010?\u001a\u00020)H\u0016¢\u0006\u0004\b@\u0010=J\u0017\u0010B\u001a\u00020\u00062\u0006\u0010A\u001a\u00020)H\u0016¢\u0006\u0004\bB\u0010CJ\u001f\u0010D\u001a\u00020\u00062\u0006\u0010>\u001a\u00020)2\u0006\u0010?\u001a\u00020)H\u0016¢\u0006\u0004\bD\u0010=J\u0019\u0010G\u001a\u00020\u00062\b\u0010F\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bG\u0010HJ\u0019\u0010I\u001a\u00020\u00062\b\u0010F\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bI\u0010HJ\u0017\u0010K\u001a\u00020\u00062\u0006\u0010J\u001a\u00020EH\u0017¢\u0006\u0004\bK\u0010HJ\u001f\u0010O\u001a\u00020\f2\u0006\u0010L\u001a\u00020\"2\u0006\u0010N\u001a\u00020MH\u0017¢\u0006\u0004\bO\u0010PJ\u001f\u0010O\u001a\u00020\f2\u0006\u0010L\u001a\u00020\n2\u0006\u0010N\u001a\u00020MH\u0017¢\u0006\u0004\bO\u0010QJ\u0017\u0010O\u001a\u00020\f2\u0006\u0010L\u001a\u00020\"H\u0016¢\u0006\u0004\bO\u0010RJ\u0017\u0010O\u001a\u00020\f2\u0006\u0010L\u001a\u00020\nH\u0016¢\u0006\u0004\bO\u0010\u000eJ7\u0010O\u001a\u00020\f2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020)2\u0006\u0010-\u001a\u00020)2\u0006\u0010N\u001a\u00020MH\u0017¢\u0006\u0004\bO\u0010SJ/\u0010O\u001a\u00020\f2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020)2\u0006\u0010-\u001a\u00020)H\u0016¢\u0006\u0004\bO\u0010TJ/\u0010O\u001a\u00020\f2\u0006\u0010*\u001a\u00020\u00172\u0006\u0010+\u001a\u00020\u00172\u0006\u0010,\u001a\u00020\u00172\u0006\u0010-\u001a\u00020\u0017H\u0016¢\u0006\u0004\bO\u0010UJ\u0017\u0010V\u001a\u00020\f2\u0006\u0010L\u001a\u00020\"H\u0017¢\u0006\u0004\bV\u0010RJ\u0017\u0010V\u001a\u00020\f2\u0006\u0010L\u001a\u00020\nH\u0017¢\u0006\u0004\bV\u0010\u000eJ/\u0010V\u001a\u00020\f2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020)2\u0006\u0010-\u001a\u00020)H\u0017¢\u0006\u0004\bV\u0010TJ/\u0010V\u001a\u00020\f2\u0006\u0010*\u001a\u00020\u00172\u0006\u0010+\u001a\u00020\u00172\u0006\u0010,\u001a\u00020\u00172\u0006\u0010-\u001a\u00020\u0017H\u0017¢\u0006\u0004\bV\u0010UJ\u001f\u0010Y\u001a\u00020\f2\u0006\u0010X\u001a\u00020W2\u0006\u0010N\u001a\u00020MH\u0017¢\u0006\u0004\bY\u0010ZJ\u0017\u0010Y\u001a\u00020\f2\u0006\u0010X\u001a\u00020WH\u0016¢\u0006\u0004\bY\u0010[J\u0017\u0010\\\u001a\u00020\f2\u0006\u0010X\u001a\u00020WH\u0017¢\u0006\u0004\b\\\u0010[J\u0011\u0010^\u001a\u0004\u0018\u00010]H\u0016¢\u0006\u0004\b^\u0010_J\u0019\u0010a\u001a\u00020\u00062\b\u0010`\u001a\u0004\u0018\u00010]H\u0016¢\u0006\u0004\ba\u0010bJ\u001f\u0010e\u001a\u00020\f2\u0006\u0010L\u001a\u00020\"2\u0006\u0010d\u001a\u00020cH\u0017¢\u0006\u0004\be\u0010fJ\u0017\u0010e\u001a\u00020\f2\u0006\u0010L\u001a\u00020\"H\u0017¢\u0006\u0004\be\u0010RJ\u001f\u0010e\u001a\u00020\f2\u0006\u0010X\u001a\u00020W2\u0006\u0010d\u001a\u00020cH\u0017¢\u0006\u0004\be\u0010gJ\u0017\u0010e\u001a\u00020\f2\u0006\u0010X\u001a\u00020WH\u0017¢\u0006\u0004\be\u0010[J7\u0010e\u001a\u00020\f2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020)2\u0006\u0010-\u001a\u00020)2\u0006\u0010d\u001a\u00020cH\u0017¢\u0006\u0004\be\u0010hJ/\u0010e\u001a\u00020\f2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020)2\u0006\u0010-\u001a\u00020)H\u0017¢\u0006\u0004\be\u0010TJ\u0017\u0010k\u001a\u00020\u00062\u0006\u0010j\u001a\u00020iH\u0016¢\u0006\u0004\bk\u0010lJ\u001f\u0010k\u001a\u00020\u00062\u0006\u0010j\u001a\u00020i2\u0006\u0010m\u001a\u00020\"H\u0016¢\u0006\u0004\bk\u0010nJ\u001f\u0010k\u001a\u00020\u00062\u0006\u0010j\u001a\u00020i2\u0006\u0010m\u001a\u00020\nH\u0016¢\u0006\u0004\bk\u0010oJ7\u0010t\u001a\u00020\u00062\u0006\u0010p\u001a\u00020\"2\u0006\u0010q\u001a\u00020)2\u0006\u0010r\u001a\u00020)2\u0006\u0010s\u001a\u00020\f2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\bt\u0010uJO\u0010t\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020)2\u0006\u0010-\u001a\u00020)2\u0006\u0010q\u001a\u00020)2\u0006\u0010r\u001a\u00020)2\u0006\u0010s\u001a\u00020\f2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\bt\u0010vJ/\u0010{\u001a\u00020\u00062\u0006\u0010w\u001a\u00020\u00172\u0006\u0010x\u001a\u00020\u00172\u0006\u0010y\u001a\u00020\u00172\u0006\u0010z\u001a\u00020\u0017H\u0016¢\u0006\u0004\b{\u0010|J1\u0010}\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b}\u0010~J4\u0010}\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u007f\u001a\u0004\u0018\u00010\n2\u0006\u0010m\u001a\u00020\"2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0005\b}\u0010\u0080\u0001J4\u0010}\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u007f\u001a\u0004\u0018\u00010\n2\u0006\u0010m\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0005\b}\u0010\u0081\u0001Jc\u0010}\u001a\u00020\u00062\b\u0010\u0083\u0001\u001a\u00030\u0082\u00012\u0007\u0010\u0084\u0001\u001a\u00020\u00172\u0007\u0010\u0085\u0001\u001a\u00020\u00172\u0007\u0010\u0086\u0001\u001a\u00020)2\u0007\u0010\u0087\u0001\u001a\u00020)2\u0007\u0010\u0088\u0001\u001a\u00020\u00172\u0007\u0010\u0089\u0001\u001a\u00020\u00172\u0007\u0010\u008a\u0001\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010#H\u0017¢\u0006\u0005\b}\u0010\u008b\u0001Jc\u0010}\u001a\u00020\u00062\b\u0010\u0083\u0001\u001a\u00030\u0082\u00012\u0007\u0010\u0084\u0001\u001a\u00020\u00172\u0007\u0010\u0085\u0001\u001a\u00020\u00172\u0007\u0010\u0086\u0001\u001a\u00020\u00172\u0007\u0010\u0087\u0001\u001a\u00020\u00172\u0007\u0010\u0088\u0001\u001a\u00020\u00172\u0007\u0010\u0089\u0001\u001a\u00020\u00172\u0007\u0010\u008a\u0001\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010#H\u0017¢\u0006\u0005\b}\u0010\u008c\u0001J*\u0010}\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010F\u001a\u00020E2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0005\b}\u0010\u008d\u0001J^\u0010\u0094\u0001\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0007\u0010\u008e\u0001\u001a\u00020\u00172\u0007\u0010\u008f\u0001\u001a\u00020\u00172\b\u0010\u0091\u0001\u001a\u00030\u0090\u00012\u0007\u0010\u0092\u0001\u001a\u00020\u00172\n\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0082\u00012\u0007\u0010\u0093\u0001\u001a\u00020\u00172\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J5\u0010\u0099\u0001\u001a\u00020\u00062\u0007\u0010\u0096\u0001\u001a\u00020)2\u0007\u0010\u0097\u0001\u001a\u00020)2\u0007\u0010\u0098\u0001\u001a\u00020)2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u001a\u0010\u009c\u0001\u001a\u00020\u00062\u0007\u0010\u009b\u0001\u001a\u00020\u0017H\u0016¢\u0006\u0005\b\u009c\u0001\u0010\u001eJ\u001c\u0010\u009c\u0001\u001a\u00020\u00062\b\u0010\u009b\u0001\u001a\u00030\u009d\u0001H\u0017¢\u0006\u0006\b\u009c\u0001\u0010\u009e\u0001J%\u0010\u009c\u0001\u001a\u00020\u00062\u0007\u0010\u009b\u0001\u001a\u00020\u00172\b\u0010 \u0001\u001a\u00030\u009f\u0001H\u0016¢\u0006\u0006\b\u009c\u0001\u0010¡\u0001J%\u0010\u009c\u0001\u001a\u00020\u00062\u0007\u0010\u009b\u0001\u001a\u00020\u00172\b\u0010 \u0001\u001a\u00030¢\u0001H\u0017¢\u0006\u0006\b\u009c\u0001\u0010£\u0001J&\u0010\u009c\u0001\u001a\u00020\u00062\b\u0010\u009b\u0001\u001a\u00030\u009d\u00012\b\u0010 \u0001\u001a\u00030¢\u0001H\u0017¢\u0006\u0006\b\u009c\u0001\u0010¤\u0001J>\u0010©\u0001\u001a\u00020\u00062\u0007\u0010¥\u0001\u001a\u00020)2\u0007\u0010¦\u0001\u001a\u00020)2\u0007\u0010§\u0001\u001a\u00020)2\u0007\u0010¨\u0001\u001a\u00020)2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0006\b©\u0001\u0010ª\u0001J6\u0010\u00ad\u0001\u001a\u00020\u00062\b\u0010«\u0001\u001a\u00030\u0090\u00012\u0007\u0010\u0084\u0001\u001a\u00020\u00172\u0007\u0010¬\u0001\u001a\u00020\u00172\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J$\u0010\u00ad\u0001\u001a\u00020\u00062\b\u0010«\u0001\u001a\u00030\u0090\u00012\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0006\b\u00ad\u0001\u0010¯\u0001J\"\u0010°\u0001\u001a\u00020\u00062\u0006\u0010p\u001a\u00020\"2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0006\b°\u0001\u0010±\u0001J:\u0010°\u0001\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020)2\u0006\u0010-\u001a\u00020)2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0006\b°\u0001\u0010ª\u0001J\u001a\u0010²\u0001\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0006\b²\u0001\u0010³\u0001J.\u0010¶\u0001\u001a\u00020\u00062\b\u0010µ\u0001\u001a\u00030´\u00012\u0006\u0010m\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010#H\u0017¢\u0006\u0006\b¶\u0001\u0010·\u0001J.\u0010¶\u0001\u001a\u00020\u00062\b\u0010µ\u0001\u001a\u00030´\u00012\u0006\u0010m\u001a\u00020\"2\b\u0010$\u001a\u0004\u0018\u00010#H\u0017¢\u0006\u0006\b¶\u0001\u0010¸\u0001J\"\u0010¹\u0001\u001a\u00020\u00062\u0006\u0010X\u001a\u00020W2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0006\b¹\u0001\u0010º\u0001J,\u0010»\u0001\u001a\u00020\u00062\u0007\u0010\u0086\u0001\u001a\u00020)2\u0007\u0010\u0087\u0001\u001a\u00020)2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0006\b»\u0001\u0010¼\u0001J8\u0010½\u0001\u001a\u00020\u00062\n\u0010«\u0001\u001a\u0005\u0018\u00010\u0090\u00012\u0007\u0010\u0084\u0001\u001a\u00020\u00172\u0007\u0010¬\u0001\u001a\u00020\u00172\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0006\b½\u0001\u0010®\u0001J$\u0010½\u0001\u001a\u00020\u00062\b\u0010«\u0001\u001a\u00030\u0090\u00012\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0006\b½\u0001\u0010¯\u0001J@\u0010Â\u0001\u001a\u00020\u00062\b\u0010¿\u0001\u001a\u00030¾\u00012\u0007\u0010À\u0001\u001a\u00020\u00172\u0007\u0010¬\u0001\u001a\u00020\u00172\b\u0010Á\u0001\u001a\u00030\u0090\u00012\u0006\u0010$\u001a\u00020#H\u0017¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J.\u0010Â\u0001\u001a\u00020\u00062\b\u0010¿\u0001\u001a\u00030Ä\u00012\b\u0010Á\u0001\u001a\u00030\u0090\u00012\u0006\u0010$\u001a\u00020#H\u0017¢\u0006\u0006\bÂ\u0001\u0010Å\u0001J\"\u0010Æ\u0001\u001a\u00020\u00062\u0006\u0010L\u001a\u00020\"2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0006\bÆ\u0001\u0010±\u0001J\"\u0010Æ\u0001\u001a\u00020\u00062\u0006\u0010x\u001a\u00020\n2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001J:\u0010Æ\u0001\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020)2\u0006\u0010-\u001a\u00020)2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0006\bÆ\u0001\u0010ª\u0001J*\u0010È\u0001\u001a\u00020\u00062\u0006\u0010x\u001a\u00020\u00172\u0006\u0010y\u001a\u00020\u00172\u0006\u0010z\u001a\u00020\u0017H\u0016¢\u0006\u0006\bÈ\u0001\u0010É\u0001J4\u0010Ì\u0001\u001a\u00020\u00062\u0006\u0010L\u001a\u00020\"2\u0007\u0010Ê\u0001\u001a\u00020)2\u0007\u0010Ë\u0001\u001a\u00020)2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0006\bÌ\u0001\u0010Í\u0001JL\u0010Ì\u0001\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020)2\u0006\u0010-\u001a\u00020)2\u0007\u0010Ê\u0001\u001a\u00020)2\u0007\u0010Ë\u0001\u001a\u00020)2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0006\bÌ\u0001\u0010Î\u0001JP\u0010Õ\u0001\u001a\u00020\u00062\u0007\u0010Ï\u0001\u001a\u00020\"2\u0007\u0010Ð\u0001\u001a\u00020)2\u0007\u0010Ñ\u0001\u001a\u00020)2\u0007\u0010Ò\u0001\u001a\u00020\"2\u0007\u0010Ó\u0001\u001a\u00020)2\u0007\u0010Ô\u0001\u001a\u00020)2\u0006\u0010$\u001a\u00020#H\u0017¢\u0006\u0006\bÕ\u0001\u0010Ö\u0001J@\u0010Õ\u0001\u001a\u00020\u00062\u0007\u0010Ï\u0001\u001a\u00020\"2\b\u0010×\u0001\u001a\u00030\u0090\u00012\u0007\u0010Ò\u0001\u001a\u00020\"2\b\u0010Ø\u0001\u001a\u00030\u0090\u00012\u0006\u0010$\u001a\u00020#H\u0017¢\u0006\u0006\bÕ\u0001\u0010Ù\u0001JS\u0010á\u0001\u001a\u00020\u00062\b\u0010Ú\u0001\u001a\u00030\u0082\u00012\u0007\u0010Û\u0001\u001a\u00020\u00172\b\u0010Ü\u0001\u001a\u00030\u0090\u00012\u0007\u0010Ý\u0001\u001a\u00020\u00172\u0007\u0010Þ\u0001\u001a\u00020\u00172\b\u0010à\u0001\u001a\u00030ß\u00012\u0006\u0010$\u001a\u00020#H\u0017¢\u0006\u0006\bá\u0001\u0010â\u0001JH\u0010ã\u0001\u001a\u00020\u00062\b\u0010¿\u0001\u001a\u00030¾\u00012\u0007\u0010À\u0001\u001a\u00020\u00172\u0007\u0010¬\u0001\u001a\u00020\u00172\u0007\u0010\u0086\u0001\u001a\u00020)2\u0007\u0010\u0087\u0001\u001a\u00020)2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0006\bã\u0001\u0010ä\u0001J6\u0010ã\u0001\u001a\u00020\u00062\b\u0010¿\u0001\u001a\u00030Ä\u00012\u0007\u0010\u0086\u0001\u001a\u00020)2\u0007\u0010\u0087\u0001\u001a\u00020)2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0006\bã\u0001\u0010å\u0001JH\u0010ã\u0001\u001a\u00020\u00062\b\u0010¿\u0001\u001a\u00030Ä\u00012\u0007\u0010æ\u0001\u001a\u00020\u00172\u0007\u0010ç\u0001\u001a\u00020\u00172\u0007\u0010\u0086\u0001\u001a\u00020)2\u0007\u0010\u0087\u0001\u001a\u00020)2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0006\bã\u0001\u0010è\u0001JH\u0010ã\u0001\u001a\u00020\u00062\b\u0010¿\u0001\u001a\u00030é\u00012\u0007\u0010æ\u0001\u001a\u00020\u00172\u0007\u0010ç\u0001\u001a\u00020\u00172\u0007\u0010\u0086\u0001\u001a\u00020)2\u0007\u0010\u0087\u0001\u001a\u00020)2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0006\bã\u0001\u0010ê\u0001JP\u0010í\u0001\u001a\u00020\u00062\b\u0010¿\u0001\u001a\u00030¾\u00012\u0007\u0010À\u0001\u001a\u00020\u00172\u0007\u0010¬\u0001\u001a\u00020\u00172\u0006\u0010X\u001a\u00020W2\u0007\u0010ë\u0001\u001a\u00020)2\u0007\u0010ì\u0001\u001a\u00020)2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0006\bí\u0001\u0010î\u0001J>\u0010í\u0001\u001a\u00020\u00062\b\u0010¿\u0001\u001a\u00030Ä\u00012\u0006\u0010X\u001a\u00020W2\u0007\u0010ë\u0001\u001a\u00020)2\u0007\u0010ì\u0001\u001a\u00020)2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0006\bí\u0001\u0010ï\u0001Jc\u0010ó\u0001\u001a\u00020\u00062\b\u0010¿\u0001\u001a\u00030¾\u00012\u0007\u0010À\u0001\u001a\u00020\u00172\u0007\u0010¬\u0001\u001a\u00020\u00172\u0007\u0010ð\u0001\u001a\u00020\u00172\u0007\u0010ñ\u0001\u001a\u00020\u00172\u0007\u0010\u0086\u0001\u001a\u00020)2\u0007\u0010\u0087\u0001\u001a\u00020)2\u0007\u0010ò\u0001\u001a\u00020\f2\u0006\u0010$\u001a\u00020#H\u0017¢\u0006\u0006\bó\u0001\u0010ô\u0001Jc\u0010ó\u0001\u001a\u00020\u00062\b\u0010¿\u0001\u001a\u00030é\u00012\u0007\u0010æ\u0001\u001a\u00020\u00172\u0007\u0010ç\u0001\u001a\u00020\u00172\u0007\u0010õ\u0001\u001a\u00020\u00172\u0007\u0010ö\u0001\u001a\u00020\u00172\u0007\u0010\u0086\u0001\u001a\u00020)2\u0007\u0010\u0087\u0001\u001a\u00020)2\u0007\u0010ò\u0001\u001a\u00020\f2\u0006\u0010$\u001a\u00020#H\u0017¢\u0006\u0006\bó\u0001\u0010÷\u0001Jc\u0010ó\u0001\u001a\u00020\u00062\b\u0010¿\u0001\u001a\u00030ø\u00012\u0007\u0010æ\u0001\u001a\u00020\u00172\u0007\u0010ç\u0001\u001a\u00020\u00172\u0007\u0010õ\u0001\u001a\u00020\u00172\u0007\u0010ö\u0001\u001a\u00020\u00172\u0007\u0010\u0086\u0001\u001a\u00020)2\u0007\u0010\u0087\u0001\u001a\u00020)2\u0007\u0010ò\u0001\u001a\u00020\f2\u0006\u0010$\u001a\u00020#H\u0017¢\u0006\u0006\bó\u0001\u0010ù\u0001J\u0088\u0001\u0010\u0082\u0002\u001a\u00020\u00062\b\u0010 \u0001\u001a\u00030ú\u00012\u0007\u0010û\u0001\u001a\u00020\u00172\b\u0010\u0091\u0001\u001a\u00030\u0090\u00012\u0007\u0010\u0092\u0001\u001a\u00020\u00172\n\u0010ü\u0001\u001a\u0005\u0018\u00010\u0090\u00012\u0007\u0010ý\u0001\u001a\u00020\u00172\n\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0082\u00012\u0007\u0010\u0093\u0001\u001a\u00020\u00172\n\u0010ÿ\u0001\u001a\u0005\u0018\u00010þ\u00012\u0007\u0010\u0080\u0002\u001a\u00020\u00172\u0007\u0010\u0081\u0002\u001a\u00020\u00172\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0006\b\u0082\u0002\u0010\u0083\u0002J\u001c\u0010\u0086\u0002\u001a\u00020\u00062\b\u0010\u0085\u0002\u001a\u00030\u0084\u0002H\u0017¢\u0006\u0006\b\u0086\u0002\u0010\u0087\u0002R0\u0010\u008d\u0002\u001a\u0004\u0018\u00010\u00018\u0000@\u0000X\u0081\u000e¢\u0006\u001d\n\u0005\bw\u0010\u0088\u0002\u0012\u0005\b\u008c\u0002\u0010\u0003\u001a\u0005\bz\u0010\u0089\u0002\"\u0006\b\u008a\u0002\u0010\u008b\u0002R\u0016\u0010\u008e\u0002\u001a\u00020\u00018BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bw\u0010\u0089\u0002¨\u0006\u008f\u0002"}, d2 = {"Landroidx/compose/ui/text/android/m1;", "Landroid/graphics/Canvas;", "<init>", "()V", "canvas", "Lkotlin/Function1;", "", "block", "e", "(Landroid/graphics/Canvas;Lkotlin/jvm/functions/Function1;)V", "Landroid/graphics/Rect;", "bounds", "", "getClipBounds", "(Landroid/graphics/Rect;)Z", "Landroid/graphics/Bitmap;", "bitmap", "setBitmap", "(Landroid/graphics/Bitmap;)V", "enableZ", "disableZ", "isOpaque", "()Z", "", "getWidth", "()I", "getHeight", "getDensity", "density", "setDensity", "(I)V", "getMaximumBitmapWidth", "getMaximumBitmapHeight", "save", "Landroid/graphics/RectF;", "Landroid/graphics/Paint;", "paint", "saveFlags", "saveLayer", "(Landroid/graphics/RectF;Landroid/graphics/Paint;I)I", "(Landroid/graphics/RectF;Landroid/graphics/Paint;)I", "", "left", "top", "right", "bottom", "(FFFFLandroid/graphics/Paint;I)I", "(FFFFLandroid/graphics/Paint;)I", "alpha", "saveLayerAlpha", "(Landroid/graphics/RectF;II)I", "(Landroid/graphics/RectF;I)I", "(FFFFII)I", "(FFFFI)I", "restore", "getSaveCount", "saveCount", "restoreToCount", "dx", "dy", "translate", "(FF)V", "sx", "sy", "scale", "degrees", "rotate", "(F)V", "skew", "Landroid/graphics/Matrix;", "matrix", "concat", "(Landroid/graphics/Matrix;)V", "setMatrix", "ctm", "getMatrix", "rect", "Landroid/graphics/Region$Op;", "op", "clipRect", "(Landroid/graphics/RectF;Landroid/graphics/Region$Op;)Z", "(Landroid/graphics/Rect;Landroid/graphics/Region$Op;)Z", "(Landroid/graphics/RectF;)Z", "(FFFFLandroid/graphics/Region$Op;)Z", "(FFFF)Z", "(IIII)Z", "clipOutRect", "Landroid/graphics/Path;", "path", "clipPath", "(Landroid/graphics/Path;Landroid/graphics/Region$Op;)Z", "(Landroid/graphics/Path;)Z", "clipOutPath", "Landroid/graphics/DrawFilter;", "getDrawFilter", "()Landroid/graphics/DrawFilter;", "filter", "setDrawFilter", "(Landroid/graphics/DrawFilter;)V", "Landroid/graphics/Canvas$EdgeType;", "type", "quickReject", "(Landroid/graphics/RectF;Landroid/graphics/Canvas$EdgeType;)Z", "(Landroid/graphics/Path;Landroid/graphics/Canvas$EdgeType;)Z", "(FFFFLandroid/graphics/Canvas$EdgeType;)Z", "Landroid/graphics/Picture;", "picture", "drawPicture", "(Landroid/graphics/Picture;)V", "dst", "(Landroid/graphics/Picture;Landroid/graphics/RectF;)V", "(Landroid/graphics/Picture;Landroid/graphics/Rect;)V", "oval", "startAngle", "sweepAngle", "useCenter", "drawArc", "(Landroid/graphics/RectF;FFZLandroid/graphics/Paint;)V", "(FFFFFFZLandroid/graphics/Paint;)V", "a", "r", "g", "b", "drawARGB", "(IIII)V", "drawBitmap", "(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V", "src", "(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Paint;)V", "(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V", "", "colors", "offset", "stride", "x", "y", "width", "height", "hasAlpha", "([IIIFFIIZLandroid/graphics/Paint;)V", "([IIIIIIIZLandroid/graphics/Paint;)V", "(Landroid/graphics/Bitmap;Landroid/graphics/Matrix;Landroid/graphics/Paint;)V", "meshWidth", "meshHeight", "", "verts", "vertOffset", "colorOffset", "drawBitmapMesh", "(Landroid/graphics/Bitmap;II[FI[IILandroid/graphics/Paint;)V", "cx", "cy", "radius", "drawCircle", "(FFFLandroid/graphics/Paint;)V", "color", "drawColor", "", "(J)V", "Landroid/graphics/PorterDuff$Mode;", "mode", "(ILandroid/graphics/PorterDuff$Mode;)V", "Landroid/graphics/BlendMode;", "(ILandroid/graphics/BlendMode;)V", "(JLandroid/graphics/BlendMode;)V", "startX", "startY", "stopX", "stopY", "drawLine", "(FFFFLandroid/graphics/Paint;)V", "pts", "count", "drawLines", "([FIILandroid/graphics/Paint;)V", "([FLandroid/graphics/Paint;)V", "drawOval", "(Landroid/graphics/RectF;Landroid/graphics/Paint;)V", "drawPaint", "(Landroid/graphics/Paint;)V", "Landroid/graphics/NinePatch;", "patch", "drawPatch", "(Landroid/graphics/NinePatch;Landroid/graphics/Rect;Landroid/graphics/Paint;)V", "(Landroid/graphics/NinePatch;Landroid/graphics/RectF;Landroid/graphics/Paint;)V", "drawPath", "(Landroid/graphics/Path;Landroid/graphics/Paint;)V", "drawPoint", "(FFLandroid/graphics/Paint;)V", "drawPoints", "", "text", "index", "pos", "drawPosText", "([CII[FLandroid/graphics/Paint;)V", "", "(Ljava/lang/String;[FLandroid/graphics/Paint;)V", "drawRect", "(Landroid/graphics/Rect;Landroid/graphics/Paint;)V", "drawRGB", "(III)V", "rx", "ry", "drawRoundRect", "(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V", "(FFFFFFLandroid/graphics/Paint;)V", "outer", "outerRx", "outerRy", "inner", "innerRx", "innerRy", "drawDoubleRoundRect", "(Landroid/graphics/RectF;FFLandroid/graphics/RectF;FFLandroid/graphics/Paint;)V", "outerRadii", "innerRadii", "(Landroid/graphics/RectF;[FLandroid/graphics/RectF;[FLandroid/graphics/Paint;)V", "glyphIds", "glyphIdOffset", "positions", "positionOffset", "glyphCount", "Landroid/graphics/fonts/Font;", "font", "drawGlyphs", "([II[FIILandroid/graphics/fonts/Font;Landroid/graphics/Paint;)V", "drawText", "([CIIFFLandroid/graphics/Paint;)V", "(Ljava/lang/String;FFLandroid/graphics/Paint;)V", "start", "end", "(Ljava/lang/String;IIFFLandroid/graphics/Paint;)V", "", "(Ljava/lang/CharSequence;IIFFLandroid/graphics/Paint;)V", "hOffset", "vOffset", "drawTextOnPath", "([CIILandroid/graphics/Path;FFLandroid/graphics/Paint;)V", "(Ljava/lang/String;Landroid/graphics/Path;FFLandroid/graphics/Paint;)V", "contextIndex", "contextCount", "isRtl", "drawTextRun", "([CIIIIFFZLandroid/graphics/Paint;)V", "contextStart", "contextEnd", "(Ljava/lang/CharSequence;IIIIFFZLandroid/graphics/Paint;)V", "Landroid/graphics/text/MeasuredText;", "(Landroid/graphics/text/MeasuredText;IIIIFFZLandroid/graphics/Paint;)V", "Landroid/graphics/Canvas$VertexMode;", "vertexCount", "texs", "texOffset", "", "indices", "indexOffset", "indexCount", "drawVertices", "(Landroid/graphics/Canvas$VertexMode;I[FI[FI[II[SIILandroid/graphics/Paint;)V", "Landroid/graphics/RenderNode;", "renderNode", "drawRenderNode", "(Landroid/graphics/RenderNode;)V", "Landroid/graphics/Canvas;", "()Landroid/graphics/Canvas;", "d", "(Landroid/graphics/Canvas;)V", "c", "_nativeCanvas", "nativeCanvas", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTextAndroidCanvas.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextAndroidCanvas.android.kt\nandroidx/compose/ui/text/android/TextAndroidCanvas\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,963:1\n99#2,5:964\n*S KotlinDebug\n*F\n+ 1 TextAndroidCanvas.android.kt\nandroidx/compose/ui/text/android/TextAndroidCanvas\n*L\n52#1:964,5\n*E\n"})
public final class m1 extends Canvas {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f36245b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private Canvas f36246a;

    private final Canvas a() {
        Canvas canvas = this.f36246a;
        if (canvas != null) {
            return canvas;
        }
        z0.a.h("Text drawing wrapper is missing a Canvas!");
        throw new KotlinNothingValueException();
    }

    @androidx.annotation.m1
    public static /* synthetic */ void c() {
    }

    @qd.m
    public final Canvas b() {
        return this.f36246a;
    }

    @Override // android.graphics.Canvas
    @androidx.annotation.x0(26)
    public boolean clipOutPath(@qd.l Path path) {
        n nVar = n.f36247a;
        Canvas canvasA = a();
        nVar.getClass();
        return canvasA.clipOutPath(path);
    }

    @Override // android.graphics.Canvas
    @androidx.annotation.x0(26)
    public boolean clipOutRect(@qd.l RectF rectF) {
        n nVar = n.f36247a;
        Canvas canvasA = a();
        nVar.getClass();
        return canvasA.clipOutRect(rectF);
    }

    @Override // android.graphics.Canvas
    @Deprecated(message = "Deprecated in Java")
    public boolean clipPath(@qd.l Path path, @qd.l Region.Op op) {
        return a().clipPath(path, op);
    }

    @Override // android.graphics.Canvas
    @Deprecated(message = "Deprecated in Java")
    public boolean clipRect(@qd.l RectF rectF, @qd.l Region.Op op) {
        return a().clipRect(rectF, op);
    }

    @Override // android.graphics.Canvas
    public void concat(@qd.m Matrix matrix) {
        a().concat(matrix);
    }

    public final void d(@qd.m Canvas canvas) {
        this.f36246a = canvas;
    }

    @Override // android.graphics.Canvas
    @androidx.annotation.x0(29)
    public void disableZ() {
        u uVar = u.f36298a;
        Canvas canvasA = a();
        uVar.getClass();
        e2.a(canvasA);
    }

    @Override // android.graphics.Canvas
    public void drawARGB(int i10, int i11, int i12, int i13) {
        a().drawARGB(i10, i11, i12, i13);
    }

    @Override // android.graphics.Canvas
    public void drawArc(@qd.l RectF rectF, float f10, float f11, boolean z10, @qd.l Paint paint) {
        a().drawArc(rectF, f10, f11, z10, paint);
    }

    @Override // android.graphics.Canvas
    public void drawBitmap(@qd.l Bitmap bitmap, float f10, float f11, @qd.m Paint paint) {
        a().drawBitmap(bitmap, f10, f11, paint);
    }

    @Override // android.graphics.Canvas
    public void drawBitmapMesh(@qd.l Bitmap bitmap, int i10, int i11, @qd.l float[] fArr, int i12, @qd.m int[] iArr, int i13, @qd.m Paint paint) {
        a().drawBitmapMesh(bitmap, i10, i11, fArr, i12, iArr, i13, paint);
    }

    @Override // android.graphics.Canvas
    public void drawCircle(float f10, float f11, float f12, @qd.l Paint paint) {
        a().drawCircle(f10, f11, f12, paint);
    }

    @Override // android.graphics.Canvas
    public void drawColor(int i10) {
        a().drawColor(i10);
    }

    @Override // android.graphics.Canvas
    @androidx.annotation.x0(29)
    public void drawDoubleRoundRect(@qd.l RectF rectF, float f10, float f11, @qd.l RectF rectF2, float f12, float f13, @qd.l Paint paint) {
        u uVar = u.f36298a;
        Canvas canvasA = a();
        uVar.getClass();
        canvasA.drawDoubleRoundRect(rectF, f10, f11, rectF2, f12, f13, paint);
    }

    @Override // android.graphics.Canvas
    @androidx.annotation.x0(31)
    public void drawGlyphs(@qd.l int[] iArr, int i10, @qd.l float[] fArr, int i11, int i12, @qd.l Font font, @qd.l Paint paint) {
        c0 c0Var = c0.f36147a;
        Canvas canvasA = a();
        c0Var.getClass();
        a0.a(canvasA, iArr, i10, fArr, i11, i12, font, paint);
    }

    @Override // android.graphics.Canvas
    public void drawLine(float f10, float f11, float f12, float f13, @qd.l Paint paint) {
        a().drawLine(f10, f11, f12, f13, paint);
    }

    @Override // android.graphics.Canvas
    public void drawLines(@qd.l float[] fArr, int i10, int i11, @qd.l Paint paint) {
        a().drawLines(fArr, i10, i11, paint);
    }

    @Override // android.graphics.Canvas
    public void drawOval(@qd.l RectF rectF, @qd.l Paint paint) {
        a().drawOval(rectF, paint);
    }

    @Override // android.graphics.Canvas
    public void drawPaint(@qd.l Paint paint) {
        a().drawPaint(paint);
    }

    @Override // android.graphics.Canvas
    @androidx.annotation.x0(31)
    public void drawPatch(@qd.l NinePatch ninePatch, @qd.l Rect rect, @qd.m Paint paint) {
        c0 c0Var = c0.f36147a;
        Canvas canvasA = a();
        c0Var.getClass();
        canvasA.drawPatch(ninePatch, rect, paint);
    }

    @Override // android.graphics.Canvas
    public void drawPath(@qd.l Path path, @qd.l Paint paint) {
        a().drawPath(path, paint);
    }

    @Override // android.graphics.Canvas
    public void drawPicture(@qd.l Picture picture) {
        a().drawPicture(picture);
    }

    @Override // android.graphics.Canvas
    public void drawPoint(float f10, float f11, @qd.l Paint paint) {
        a().drawPoint(f10, f11, paint);
    }

    @Override // android.graphics.Canvas
    public void drawPoints(@qd.m float[] fArr, int i10, int i11, @qd.l Paint paint) {
        a().drawPoints(fArr, i10, i11, paint);
    }

    @Override // android.graphics.Canvas
    @Deprecated(message = "Deprecated in Java")
    public void drawPosText(@qd.l char[] cArr, int i10, int i11, @qd.l float[] fArr, @qd.l Paint paint) {
        a().drawPosText(cArr, i10, i11, fArr, paint);
    }

    @Override // android.graphics.Canvas
    public void drawRGB(int i10, int i11, int i12) {
        a().drawRGB(i10, i11, i12);
    }

    @Override // android.graphics.Canvas
    public void drawRect(@qd.l RectF rectF, @qd.l Paint paint) {
        a().drawRect(rectF, paint);
    }

    @Override // android.graphics.Canvas
    @androidx.annotation.x0(29)
    public void drawRenderNode(@qd.l RenderNode renderNode) {
        u uVar = u.f36298a;
        Canvas canvasA = a();
        uVar.getClass();
        v6.a(canvasA, renderNode);
    }

    @Override // android.graphics.Canvas
    public void drawRoundRect(@qd.l RectF rectF, float f10, float f11, @qd.l Paint paint) {
        a().drawRoundRect(rectF, f10, f11, paint);
    }

    @Override // android.graphics.Canvas
    public void drawText(@qd.l char[] cArr, int i10, int i11, float f10, float f11, @qd.l Paint paint) {
        a().drawText(cArr, i10, i11, f10, f11, paint);
    }

    @Override // android.graphics.Canvas
    public void drawTextOnPath(@qd.l char[] cArr, int i10, int i11, @qd.l Path path, float f10, float f11, @qd.l Paint paint) {
        a().drawTextOnPath(cArr, i10, i11, path, f10, f11, paint);
    }

    @Override // android.graphics.Canvas
    @androidx.annotation.x0(23)
    public void drawTextRun(@qd.l char[] cArr, int i10, int i11, int i12, int i13, float f10, float f11, boolean z10, @qd.l Paint paint) {
        m mVar = m.f36244a;
        Canvas canvasA = a();
        mVar.getClass();
        canvasA.drawTextRun(cArr, i10, i11, i12, i13, f10, f11, z10, paint);
    }

    @Override // android.graphics.Canvas
    public void drawVertices(@qd.l Canvas.VertexMode vertexMode, int i10, @qd.l float[] fArr, int i11, @qd.m float[] fArr2, int i12, @qd.m int[] iArr, int i13, @qd.m short[] sArr, int i14, int i15, @qd.l Paint paint) {
        a().drawVertices(vertexMode, i10, fArr, i11, fArr2, i12, iArr, i13, sArr, i14, i15, paint);
    }

    public final void e(@qd.l Canvas canvas, @qd.l Function1<? super Canvas, Unit> function1) {
        this.f36246a = canvas;
        try {
            function1.invoke(this);
        } finally {
            this.f36246a = null;
        }
    }

    @Override // android.graphics.Canvas
    @androidx.annotation.x0(29)
    public void enableZ() {
        u uVar = u.f36298a;
        Canvas canvasA = a();
        uVar.getClass();
        d2.a(canvasA);
    }

    @Override // android.graphics.Canvas
    public boolean getClipBounds(@qd.l Rect rect) {
        boolean clipBounds = a().getClipBounds(rect);
        if (clipBounds) {
            rect.set(0, 0, rect.width(), Integer.MAX_VALUE);
        }
        return clipBounds;
    }

    @Override // android.graphics.Canvas
    public int getDensity() {
        return a().getDensity();
    }

    @Override // android.graphics.Canvas
    @qd.m
    public DrawFilter getDrawFilter() {
        return a().getDrawFilter();
    }

    @Override // android.graphics.Canvas
    public int getHeight() {
        return a().getHeight();
    }

    @Override // android.graphics.Canvas
    @Deprecated(message = "Deprecated in Java")
    public void getMatrix(@qd.l Matrix matrix) {
        a().getMatrix(matrix);
    }

    @Override // android.graphics.Canvas
    public int getMaximumBitmapHeight() {
        return a().getMaximumBitmapHeight();
    }

    @Override // android.graphics.Canvas
    public int getMaximumBitmapWidth() {
        return a().getMaximumBitmapWidth();
    }

    @Override // android.graphics.Canvas
    public int getSaveCount() {
        return a().getSaveCount();
    }

    @Override // android.graphics.Canvas
    public int getWidth() {
        return a().getWidth();
    }

    @Override // android.graphics.Canvas
    public boolean isOpaque() {
        return a().isOpaque();
    }

    @Override // android.graphics.Canvas
    @Deprecated(message = "Deprecated in Java")
    public boolean quickReject(@qd.l RectF rectF, @qd.l Canvas.EdgeType edgeType) {
        return a().quickReject(rectF, edgeType);
    }

    @Override // android.graphics.Canvas
    public void restore() {
        a().restore();
    }

    @Override // android.graphics.Canvas
    public void restoreToCount(int i10) {
        a().restoreToCount(i10);
    }

    @Override // android.graphics.Canvas
    public void rotate(float f10) {
        a().rotate(f10);
    }

    @Override // android.graphics.Canvas
    public int save() {
        return a().save();
    }

    @Override // android.graphics.Canvas
    @Deprecated(message = "Deprecated in Java")
    public int saveLayer(@qd.m RectF rectF, @qd.m Paint paint, int i10) {
        return a().saveLayer(rectF, paint, i10);
    }

    @Override // android.graphics.Canvas
    @Deprecated(message = "Deprecated in Java")
    public int saveLayerAlpha(@qd.m RectF rectF, int i10, int i11) {
        return a().saveLayerAlpha(rectF, i10, i11);
    }

    @Override // android.graphics.Canvas
    public void scale(float f10, float f11) {
        a().scale(f10, f11);
    }

    @Override // android.graphics.Canvas
    public void setBitmap(@qd.m Bitmap bitmap) {
        a().setBitmap(bitmap);
    }

    @Override // android.graphics.Canvas
    public void setDensity(int i10) {
        a().setDensity(i10);
    }

    @Override // android.graphics.Canvas
    public void setDrawFilter(@qd.m DrawFilter drawFilter) {
        a().setDrawFilter(drawFilter);
    }

    @Override // android.graphics.Canvas
    public void setMatrix(@qd.m Matrix matrix) {
        a().setMatrix(matrix);
    }

    @Override // android.graphics.Canvas
    public void skew(float f10, float f11) {
        a().skew(f10, f11);
    }

    @Override // android.graphics.Canvas
    public void translate(float f10, float f11) {
        a().translate(f10, f11);
    }

    @Override // android.graphics.Canvas
    public boolean clipPath(@qd.l Path path) {
        return a().clipPath(path);
    }

    @Override // android.graphics.Canvas
    @Deprecated(message = "Deprecated in Java")
    public boolean clipRect(@qd.l Rect rect, @qd.l Region.Op op) {
        return a().clipRect(rect, op);
    }

    @Override // android.graphics.Canvas
    public void drawArc(float f10, float f11, float f12, float f13, float f14, float f15, boolean z10, @qd.l Paint paint) {
        a().drawArc(f10, f11, f12, f13, f14, f15, z10, paint);
    }

    @Override // android.graphics.Canvas
    public void drawBitmap(@qd.l Bitmap bitmap, @qd.m Rect rect, @qd.l RectF rectF, @qd.m Paint paint) {
        a().drawBitmap(bitmap, rect, rectF, paint);
    }

    @Override // android.graphics.Canvas
    @androidx.annotation.x0(29)
    public void drawColor(long j10) {
        u uVar = u.f36298a;
        Canvas canvasA = a();
        uVar.getClass();
        canvasA.drawColor(j10);
    }

    @Override // android.graphics.Canvas
    public void drawLines(@qd.l float[] fArr, @qd.l Paint paint) {
        a().drawLines(fArr, paint);
    }

    @Override // android.graphics.Canvas
    public void drawOval(float f10, float f11, float f12, float f13, @qd.l Paint paint) {
        a().drawOval(f10, f11, f12, f13, paint);
    }

    @Override // android.graphics.Canvas
    public void drawPicture(@qd.l Picture picture, @qd.l RectF rectF) {
        a().drawPicture(picture, rectF);
    }

    @Override // android.graphics.Canvas
    public void drawPoints(@qd.l float[] fArr, @qd.l Paint paint) {
        a().drawPoints(fArr, paint);
    }

    @Override // android.graphics.Canvas
    @Deprecated(message = "Deprecated in Java")
    public void drawPosText(@qd.l String str, @qd.l float[] fArr, @qd.l Paint paint) {
        a().drawPosText(str, fArr, paint);
    }

    @Override // android.graphics.Canvas
    public void drawRect(@qd.l Rect rect, @qd.l Paint paint) {
        a().drawRect(rect, paint);
    }

    @Override // android.graphics.Canvas
    public void drawRoundRect(float f10, float f11, float f12, float f13, float f14, float f15, @qd.l Paint paint) {
        a().drawRoundRect(f10, f11, f12, f13, f14, f15, paint);
    }

    @Override // android.graphics.Canvas
    public void drawText(@qd.l String str, float f10, float f11, @qd.l Paint paint) {
        a().drawText(str, f10, f11, paint);
    }

    @Override // android.graphics.Canvas
    public void drawTextOnPath(@qd.l String str, @qd.l Path path, float f10, float f11, @qd.l Paint paint) {
        a().drawTextOnPath(str, path, f10, f11, paint);
    }

    @Override // android.graphics.Canvas
    @androidx.annotation.x0(30)
    public boolean quickReject(@qd.l RectF rectF) {
        y yVar = y.f36301a;
        Canvas canvasA = a();
        yVar.getClass();
        return canvasA.quickReject(rectF);
    }

    @Override // android.graphics.Canvas
    public int saveLayer(@qd.m RectF rectF, @qd.m Paint paint) {
        return a().saveLayer(rectF, paint);
    }

    @Override // android.graphics.Canvas
    public int saveLayerAlpha(@qd.m RectF rectF, int i10) {
        return a().saveLayerAlpha(rectF, i10);
    }

    @Override // android.graphics.Canvas
    @androidx.annotation.x0(26)
    public boolean clipOutRect(@qd.l Rect rect) {
        n nVar = n.f36247a;
        Canvas canvasA = a();
        nVar.getClass();
        return canvasA.clipOutRect(rect);
    }

    @Override // android.graphics.Canvas
    public boolean clipRect(@qd.l RectF rectF) {
        return a().clipRect(rectF);
    }

    @Override // android.graphics.Canvas
    public void drawBitmap(@qd.l Bitmap bitmap, @qd.m Rect rect, @qd.l Rect rect2, @qd.m Paint paint) {
        a().drawBitmap(bitmap, rect, rect2, paint);
    }

    @Override // android.graphics.Canvas
    @androidx.annotation.x0(31)
    public void drawPatch(@qd.l NinePatch ninePatch, @qd.l RectF rectF, @qd.m Paint paint) {
        c0 c0Var = c0.f36147a;
        Canvas canvasA = a();
        c0Var.getClass();
        b0.a(canvasA, ninePatch, rectF, paint);
    }

    @Override // android.graphics.Canvas
    public void drawPicture(@qd.l Picture picture, @qd.l Rect rect) {
        a().drawPicture(picture, rect);
    }

    @Override // android.graphics.Canvas
    public void drawRect(float f10, float f11, float f12, float f13, @qd.l Paint paint) {
        a().drawRect(f10, f11, f12, f13, paint);
    }

    @Override // android.graphics.Canvas
    public void drawText(@qd.l String str, int i10, int i11, float f10, float f11, @qd.l Paint paint) {
        a().drawText(str, i10, i11, f10, f11, paint);
    }

    @Override // android.graphics.Canvas
    @Deprecated(message = "Deprecated in Java")
    public int saveLayer(float f10, float f11, float f12, float f13, @qd.m Paint paint, int i10) {
        return a().saveLayer(f10, f11, f12, f13, paint, i10);
    }

    @Override // android.graphics.Canvas
    @Deprecated(message = "Deprecated in Java")
    public int saveLayerAlpha(float f10, float f11, float f12, float f13, int i10, int i11) {
        return a().saveLayerAlpha(f10, f11, f12, f13, i10, i11);
    }

    @Override // android.graphics.Canvas
    public boolean clipRect(@qd.l Rect rect) {
        return a().clipRect(rect);
    }

    @Override // android.graphics.Canvas
    @Deprecated(message = "Deprecated in Java")
    public void drawBitmap(@qd.l int[] iArr, int i10, int i11, float f10, float f11, int i12, int i13, boolean z10, @qd.m Paint paint) {
        a().drawBitmap(iArr, i10, i11, f10, f11, i12, i13, z10, paint);
    }

    @Override // android.graphics.Canvas
    public void drawColor(int i10, @qd.l PorterDuff.Mode mode) {
        a().drawColor(i10, mode);
    }

    @Override // android.graphics.Canvas
    public void drawText(@qd.l CharSequence charSequence, int i10, int i11, float f10, float f11, @qd.l Paint paint) {
        a().drawText(charSequence, i10, i11, f10, f11, paint);
    }

    @Override // android.graphics.Canvas
    @Deprecated(message = "Deprecated in Java")
    public boolean quickReject(@qd.l Path path, @qd.l Canvas.EdgeType edgeType) {
        return a().quickReject(path, edgeType);
    }

    @Override // android.graphics.Canvas
    public int saveLayer(float f10, float f11, float f12, float f13, @qd.m Paint paint) {
        return a().saveLayer(f10, f11, f12, f13, paint);
    }

    @Override // android.graphics.Canvas
    public int saveLayerAlpha(float f10, float f11, float f12, float f13, int i10) {
        return a().saveLayerAlpha(f10, f11, f12, f13, i10);
    }

    @Override // android.graphics.Canvas
    @androidx.annotation.x0(26)
    public boolean clipOutRect(float f10, float f11, float f12, float f13) {
        n nVar = n.f36247a;
        Canvas canvasA = a();
        nVar.getClass();
        return canvasA.clipOutRect(f10, f11, f12, f13);
    }

    @Override // android.graphics.Canvas
    @Deprecated(message = "Deprecated in Java")
    public boolean clipRect(float f10, float f11, float f12, float f13, @qd.l Region.Op op) {
        return a().clipRect(f10, f11, f12, f13, op);
    }

    @Override // android.graphics.Canvas
    @Deprecated(message = "Deprecated in Java")
    public void drawBitmap(@qd.l int[] iArr, int i10, int i11, int i12, int i13, int i14, int i15, boolean z10, @qd.m Paint paint) {
        a().drawBitmap(iArr, i10, i11, i12, i13, i14, i15, z10, paint);
    }

    @Override // android.graphics.Canvas
    @androidx.annotation.x0(29)
    public void drawColor(int i10, @qd.l BlendMode blendMode) {
        u uVar = u.f36298a;
        Canvas canvasA = a();
        uVar.getClass();
        canvasA.drawColor(i10, blendMode);
    }

    @Override // android.graphics.Canvas
    @androidx.annotation.x0(29)
    public void drawDoubleRoundRect(@qd.l RectF rectF, @qd.l float[] fArr, @qd.l RectF rectF2, @qd.l float[] fArr2, @qd.l Paint paint) {
        u uVar = u.f36298a;
        Canvas canvasA = a();
        uVar.getClass();
        canvasA.drawDoubleRoundRect(rectF, fArr, rectF2, fArr2, paint);
    }

    @Override // android.graphics.Canvas
    @androidx.annotation.x0(23)
    public void drawTextRun(@qd.l CharSequence charSequence, int i10, int i11, int i12, int i13, float f10, float f11, boolean z10, @qd.l Paint paint) {
        m mVar = m.f36244a;
        Canvas canvasA = a();
        mVar.getClass();
        canvasA.drawTextRun(charSequence, i10, i11, i12, i13, f10, f11, z10, paint);
    }

    @Override // android.graphics.Canvas
    @androidx.annotation.x0(30)
    public boolean quickReject(@qd.l Path path) {
        y yVar = y.f36301a;
        Canvas canvasA = a();
        yVar.getClass();
        return canvasA.quickReject(path);
    }

    @Override // android.graphics.Canvas
    public boolean clipRect(float f10, float f11, float f12, float f13) {
        return a().clipRect(f10, f11, f12, f13);
    }

    @Override // android.graphics.Canvas
    public void drawBitmap(@qd.l Bitmap bitmap, @qd.l Matrix matrix, @qd.m Paint paint) {
        a().drawBitmap(bitmap, matrix, paint);
    }

    @Override // android.graphics.Canvas
    @androidx.annotation.x0(26)
    public boolean clipOutRect(int i10, int i11, int i12, int i13) {
        n nVar = n.f36247a;
        Canvas canvasA = a();
        nVar.getClass();
        return canvasA.clipOutRect(i10, i11, i12, i13);
    }

    @Override // android.graphics.Canvas
    public boolean clipRect(int i10, int i11, int i12, int i13) {
        return a().clipRect(i10, i11, i12, i13);
    }

    @Override // android.graphics.Canvas
    @androidx.annotation.x0(29)
    public void drawColor(long j10, @qd.l BlendMode blendMode) {
        u uVar = u.f36298a;
        Canvas canvasA = a();
        uVar.getClass();
        canvasA.drawColor(j10, blendMode);
    }

    @Override // android.graphics.Canvas
    @Deprecated(message = "Deprecated in Java")
    public boolean quickReject(float f10, float f11, float f12, float f13, @qd.l Canvas.EdgeType edgeType) {
        return a().quickReject(f10, f11, f12, f13, edgeType);
    }

    @Override // android.graphics.Canvas
    @androidx.annotation.x0(30)
    public boolean quickReject(float f10, float f11, float f12, float f13) {
        y yVar = y.f36301a;
        Canvas canvasA = a();
        yVar.getClass();
        return canvasA.quickReject(f10, f11, f12, f13);
    }

    @Override // android.graphics.Canvas
    @androidx.annotation.x0(29)
    public void drawTextRun(@qd.l MeasuredText measuredText, int i10, int i11, int i12, int i13, float f10, float f11, boolean z10, @qd.l Paint paint) {
        u uVar = u.f36298a;
        Canvas canvasA = a();
        uVar.getClass();
        canvasA.drawTextRun(measuredText, i10, i11, i12, i13, f10, f11, z10, paint);
    }
}