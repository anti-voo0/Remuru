package androidx.compose.material3;

import androidx.compose.foundation.layout.t;
import androidx.compose.material3.x5;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Chip.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aª\u0001\u0010\u0015\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0015\b\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a¨\u0001\u0010\u0018\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0015\b\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001aª\u0001\u0010\u001a\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0015\b\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u001a\u0010\u0016\u001a¨\u0001\u0010\u001b\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0015\b\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u001b\u0010\u0019\u001a²\u0001\u0010\u001f\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0015\b\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u001d2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u001f\u0010 \u001a²\u0001\u0010!\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0015\b\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u001d2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b!\u0010 \u001aÉ\u0001\u0010#\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0015\b\u0002\u0010\"\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0015\b\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u001d2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b#\u0010$\u001a\u0093\u0001\u0010&\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0015\b\u0002\u0010%\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b&\u0010'\u001a\u0091\u0001\u0010(\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0015\b\u0002\u0010%\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b(\u0010)\u001a\u0093\u0001\u0010*\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0015\b\u0002\u0010%\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b*\u0010'\u001a\u0091\u0001\u0010+\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0015\b\u0002\u0010%\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b+\u0010)\u001a¸\u0001\u00104\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\b\u001a\u00020\u00072\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00032\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.2\u0013\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0013\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u0002022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0003¢\u0006\u0004\b4\u00105\u001aÍ\u0001\u00106\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\b\u001a\u00020\u00072\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00032\u0006\u0010-\u001a\u00020,2\u0013\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0013\u0010\"\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0013\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u001d2\b\u0010\u0010\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u0002022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0003¢\u0006\u0004\b6\u00107\u001a\u0091\u0001\u0010:\u001a\u00020\u00012\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00032\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.2\u0013\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0013\u0010\"\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0013\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0006\u00108\u001a\u00020.2\u0006\u00109\u001a\u00020.2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u000202H\u0003¢\u0006\u0004\b:\u0010;\u001a\u0091\u0001\u0010<\u001a\u00020\u00012\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00032\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.2\u0013\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0013\u0010\"\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0013\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0006\u00108\u001a\u00020.2\u0006\u00109\u001a\u00020.2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u000202H\u0003¢\u0006\u0004\b<\u0010;\u001aN\u0010=\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0013\u0010\"\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0013\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0006\u00108\u001a\u00020.H\u0003¢\u0006\u0004\b=\u0010>\u001a9\u0010?\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0013\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00032\u0006\u00109\u001a\u00020.H\u0003¢\u0006\u0004\b?\u0010@\u001a'\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000B\"\u0004\b\u0000\u0010&2\b\u0010A\u001a\u0004\u0018\u00018\u0000H\u0003¢\u0006\u0004\bC\u0010D\u001a-\u0010H\u001a\u0002022\b\b\u0002\u0010E\u001a\u00020\u00072\b\b\u0002\u0010F\u001a\u00020\u00072\b\b\u0002\u0010G\u001a\u00020\u0007H\u0002¢\u0006\u0004\bH\u0010I\"\u0014\u0010L\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010K\"\u0014\u0010O\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010N\"\u0014\u0010Q\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010N\"\u0014\u0010S\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010N\"\u0014\u0010W\u001a\u00020T8\u0002X\u0082T¢\u0006\u0006\n\u0004\bU\u0010V\"\u0014\u0010Y\u001a\u00020T8\u0002X\u0082T¢\u0006\u0006\n\u0004\bX\u0010V\"\u0014\u0010[\u001a\u00020T8\u0002X\u0082T¢\u0006\u0006\n\u0004\bZ\u0010V\"\u0018\u0010_\u001a\u00020\r*\u00020\\8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^¨\u0006`"}, d2 = {"Lkotlin/Function0;", "", "onClick", "Landroidx/compose/runtime/q;", "label", "Landroidx/compose/ui/g0;", "modifier", "", "enabled", "leadingIcon", "trailingIcon", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/material3/e5;", "colors", "Landroidx/compose/material3/f5;", "elevation", "Landroidx/compose/foundation/l1;", "border", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "t", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/e5;Landroidx/compose/material3/f5;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;III)V", "Landroidx/compose/material3/d5;", "u", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/e5;Landroidx/compose/material3/f5;Landroidx/compose/material3/d5;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;III)V", "C", "D", "selected", "Landroidx/compose/material3/vw;", "Landroidx/compose/material3/ww;", "M", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/vw;Landroidx/compose/material3/ww;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;III)V", "G", "avatar", "O", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/vw;Landroidx/compose/material3/ww;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;III)V", "icon", "T", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/e5;Landroidx/compose/material3/f5;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V", "U", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/e5;Landroidx/compose/material3/f5;Landroidx/compose/material3/d5;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V", "I", "J", "Landroidx/compose/ui/text/v4;", "labelTextStyle", "Landroidx/compose/ui/graphics/h2;", "labelColor", "Landroidx/compose/ui/unit/i;", "minHeight", "Landroidx/compose/foundation/layout/g8;", "paddingValues", "x", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;JLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/e5;Landroidx/compose/material3/f5;Landroidx/compose/foundation/l1;FLandroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V", "Q", "(ZLandroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/vw;Landroidx/compose/material3/ww;Landroidx/compose/foundation/l1;FLandroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V", "leadingIconColor", "trailingIconColor", "y", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;JLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JJFLandroidx/compose/foundation/layout/g8;Landroidx/compose/runtime/h0;I)V", "r", "g0", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JLandroidx/compose/runtime/h0;I)Lkotlin/jvm/functions/Function2;", "i0", "(Lkotlin/jvm/functions/Function2;JLandroidx/compose/runtime/h0;I)Lkotlin/jvm/functions/Function2;", "targetValue", "Landroidx/compose/runtime/d9;", "h0", "(Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "hasAvatar", "hasLeadingIcon", "hasTrailingIcon", "e0", "(ZZZ)Landroidx/compose/foundation/layout/g8;", "a", "F", "HorizontalElementsPadding", "b", "Landroidx/compose/foundation/layout/g8;", "AssistChipPadding", "c", "FilterChipPadding", "d", "SuggestionChipPadding", "", "e", "Ljava/lang/String;", "LeadingIconLayoutId", "f", "LabelLayoutId", "g", "TrailingIconLayoutId", "Landroidx/compose/material3/o6;", "d0", "(Landroidx/compose/material3/o6;)Landroidx/compose/material3/e5;", "defaultSuggestionChipColors", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2969:1\n1282#2,6:2970\n1282#2,6:2976\n1282#2,6:2982\n1282#2,6:2988\n1282#2,6:2994\n1282#2,6:3000\n1282#2,6:3007\n1282#2,6:3013\n1282#2,6:3020\n113#3:3006\n113#3:3019\n113#3:3027\n113#3:3028\n113#3:3029\n1#4:3026\n*S KotlinDebug\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipKt\n*L\n230#1:2970,6\n388#1:2976,6\n827#1:2982,6\n979#1:2988,6\n1960#1:2994,6\n1963#1:3000,6\n2006#1:3007,6\n2010#1:3013,6\n2250#1:3020,6\n1967#1:3006\n2014#1:3019\n2949#1:3027\n2950#1:3028\n2955#1:3029\n*E\n"})
public final class x5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f28749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.layout.g8 f28750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.layout.g8 f28751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.layout.g8 f28752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final String f28753e = "leadingIcon";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final String f28754f = "label";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final String f28755g = "trailingIcon";

    /* JADX INFO: compiled from: Chip.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nChip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipKt$AnimatingChipContent$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,2969:1\n1282#2,6:2970\n79#3,6:2976\n86#3,3:2991\n89#3,2:3000\n79#3,6:3009\n86#3,3:3024\n89#3,2:3033\n93#3:3038\n93#3:3042\n347#4,9:2982\n356#4:3002\n347#4,9:3015\n356#4,3:3035\n357#4,2:3040\n4206#5,6:2994\n4206#5,6:3027\n99#6,6:3003\n106#6:3039\n*S KotlinDebug\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipKt$AnimatingChipContent$1\n*L\n2198#1:2970,6\n2125#1:2976,6\n2125#1:2991,3\n2125#1:3000,2\n2159#1:3009,6\n2159#1:3024,3\n2159#1:3033,2\n2159#1:3038\n2125#1:3042\n2125#1:2982,9\n2125#1:3002\n2159#1:3015,9\n2159#1:3035,3\n2125#1:3040,2\n2125#1:2994,6\n2159#1:3027,6\n2159#1:3003,6\n2159#1:3039\n*E\n"})
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f28756a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.g8 f28757b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28758c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28759d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28760e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f28761f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28762g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ long f28763h;

        /* JADX INFO: renamed from: androidx.compose.material3.x5$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Chip.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nChip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipKt$AnimatingChipContent$1$2$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2969:1\n70#2:2970\n66#2,10:2971\n77#2:3011\n79#3,6:2981\n86#3,3:2996\n89#3,2:3005\n93#3:3010\n347#4,9:2987\n356#4,3:3007\n4206#5,6:2999\n*S KotlinDebug\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipKt$AnimatingChipContent$1$2$1\n*L\n2151#1:2970\n2151#1:2971,10\n2151#1:3011\n2151#1:2981,6\n2151#1:2996,3\n2151#1:3005,2\n2151#1:3010\n2151#1:2987,9\n2151#1:3007,3\n2151#1:2999,6\n*E\n"})
        static final class C0207a implements Function3<androidx.compose.animation.q, androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28764a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28765b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ long f28766c;

            /* JADX WARN: Multi-variable type inference failed */
            C0207a(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, long j10) {
                this.f28764a = function2;
                this.f28765b = function22;
                this.f28766c = j10;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.animation.q qVar, androidx.compose.runtime.h0 h0Var, int i10) {
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(687705959, i10, -1, "androidx.compose.material3.AnimatingChipContent.<anonymous>.<anonymous>.<anonymous> (Chip.kt:2145)");
                }
                androidx.compose.runtime.d9 d9VarH0 = x5.h0(x5.g0(this.f28764a, this.f28765b, this.f28766c, h0Var, 0), h0Var, 0);
                androidx.compose.ui.e eVarI = androidx.compose.ui.e.f31990a.i();
                g0.a aVar = androidx.compose.ui.g0.O;
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(eVarI, false);
                int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU = h0Var.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, aVar);
                g.a aVar2 = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
                if (h0Var.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0Var.A();
                if (h0Var.Y()) {
                    h0Var.z0(function0B);
                } else {
                    h0Var.v();
                }
                Function2 function2A = androidx.compose.material.n.a(aVar2, h0Var, f1VarK, h0Var, z0VarU);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
                }
                androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar2.g());
                Function2 function2 = (Function2) d9VarH0.getValue();
                if (function2 == null) {
                    h0Var.N(-1538103400);
                } else {
                    h0Var.N(-326710903);
                    function2.invoke(h0Var, 0);
                }
                h0Var.J();
                h0Var.y();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit r(androidx.compose.animation.q qVar, androidx.compose.runtime.h0 h0Var, Integer num) {
                d(qVar, h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: Chip.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nChip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipKt$AnimatingChipContent$1$2$3\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2969:1\n70#2:2970\n66#2,10:2971\n77#2:3011\n79#3,6:2981\n86#3,3:2996\n89#3,2:3005\n93#3:3010\n347#4,9:2987\n356#4,3:3007\n4206#5,6:2999\n*S KotlinDebug\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipKt$AnimatingChipContent$1$2$3\n*L\n2189#1:2970\n2189#1:2971,10\n2189#1:3011\n2189#1:2981,6\n2189#1:2996,3\n2189#1:3005,2\n2189#1:3010\n2189#1:2987,9\n2189#1:3007,3\n2189#1:2999,6\n*E\n"})
        static final class b implements Function3<androidx.compose.animation.q, androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28767a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ long f28768b;

            /* JADX WARN: Multi-variable type inference failed */
            b(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, long j10) {
                this.f28767a = function2;
                this.f28768b = j10;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.animation.q qVar, androidx.compose.runtime.h0 h0Var, int i10) {
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(1905252304, i10, -1, "androidx.compose.material3.AnimatingChipContent.<anonymous>.<anonymous>.<anonymous> (Chip.kt:2183)");
                }
                androidx.compose.runtime.d9 d9VarH0 = x5.h0(x5.i0(this.f28767a, this.f28768b, h0Var, 0), h0Var, 0);
                androidx.compose.ui.e eVarI = androidx.compose.ui.e.f31990a.i();
                g0.a aVar = androidx.compose.ui.g0.O;
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(eVarI, false);
                int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU = h0Var.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, aVar);
                g.a aVar2 = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
                if (h0Var.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0Var.A();
                if (h0Var.Y()) {
                    h0Var.z0(function0B);
                } else {
                    h0Var.v();
                }
                Function2 function2A = androidx.compose.material.n.a(aVar2, h0Var, f1VarK, h0Var, z0VarU);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
                }
                androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar2.g());
                Function2 function2 = (Function2) d9VarH0.getValue();
                if (function2 == null) {
                    h0Var.N(-2101783313);
                } else {
                    h0Var.N(-344894126);
                    function2.invoke(h0Var, 0);
                }
                h0Var.J();
                h0Var.y();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit r(androidx.compose.animation.q qVar, androidx.compose.runtime.h0 h0Var, Integer num) {
                d(qVar, h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(float f10, androidx.compose.foundation.layout.g8 g8Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, long j10, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, long j11) {
            this.f28756a = f10;
            this.f28757b = g8Var;
            this.f28758c = function2;
            this.f28759d = function22;
            this.f28760e = function23;
            this.f28761f = j10;
            this.f28762g = function24;
            this.f28763h = j11;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            g0.a aVar;
            boolean z10;
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-668234218, i10, -1, "androidx.compose.material3.AnimatingChipContent.<anonymous> (Chip.kt:2120)");
            }
            androidx.compose.animation.core.z0 z0VarB = jm.b(c0.h1.SlowEffects, h0Var, 6);
            androidx.compose.animation.core.z0 z0VarB2 = jm.b(c0.h1.FastEffects, h0Var, 6);
            androidx.compose.animation.core.z0 z0VarB3 = jm.b(c0.h1.FastSpatial, h0Var, 6);
            androidx.compose.animation.core.z0 z0VarB4 = jm.b(c0.h1.DefaultEffects, h0Var, 6);
            g0.a aVar2 = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarQ = androidx.compose.foundation.layout.d8.q(androidx.compose.foundation.layout.u9.b(aVar2, 0.0f, this.f28756a, 1, null), this.f28757b);
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new a6();
                h0Var.h0(objR0);
            }
            a6 a6Var = (a6) objR0;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f28758c;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function22 = this.f28759d;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function23 = this.f28760e;
            long j10 = this.f28761f;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function24 = this.f28762g;
            long j11 = this.f28763h;
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarQ);
            g.a aVar3 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar3.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            androidx.compose.runtime.q9.o(h0Var, a6Var, aVar3.f());
            androidx.compose.runtime.q9.o(h0Var, z0VarU, aVar3.h());
            Function2<androidx.compose.ui.node.g, Integer, Unit> function2C = aVar3.c();
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2C);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar3.g());
            androidx.compose.ui.g0 g0VarB = androidx.compose.ui.layout.n0.b(aVar2, "leadingIcon");
            if (function2 == null && function22 == null) {
                aVar = aVar2;
                z10 = false;
            } else {
                aVar = aVar2;
                z10 = true;
            }
            e.a aVar4 = androidx.compose.ui.e.f31990a;
            g0.a aVar5 = aVar;
            androidx.compose.animation.p.j(z10, g0VarB, androidx.compose.animation.l0.j(z0VarB3, aVar4.u(), false, null, 12, null).c(androidx.compose.animation.l0.p(z0VarB, 0.0f, 2, null)), androidx.compose.animation.l0.z(z0VarB4, aVar4.u(), false, null, 12, null).d(androidx.compose.animation.l0.r(z0VarB2, 0.0f, 2, null)), null, androidx.compose.runtime.internal.a0.e(687705959, true, new C0207a(function2, function22, j10), h0Var, 54), h0Var, 196656, 16);
            androidx.compose.ui.g0 g0VarU = androidx.compose.foundation.layout.d8.u(androidx.compose.ui.layout.n0.b(aVar5, "label"), x5.f28749a, 0.0f, 2, null);
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(androidx.compose.foundation.layout.t.f10416a.w(), aVar4.q(), h0Var, 54);
            int iJ2 = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU2 = h0Var.u();
            androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0Var, g0VarU);
            Function0<androidx.compose.ui.node.g> function0B2 = aVar3.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B2);
            } else {
                h0Var.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar3, h0Var, f1VarE, h0Var, z0VarU2);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ2))) {
                androidx.compose.material.o.a(iJ2, h0Var, iJ2, function2A);
            }
            function24.invoke(h0Var, androidx.compose.material.j.a(aVar3, h0Var, g0VarN2, 0));
            h0Var.y();
            androidx.compose.animation.p.j(function23 != null, androidx.compose.ui.layout.n0.b(aVar5, "trailingIcon"), androidx.compose.animation.l0.j(z0VarB3, aVar4.s(), false, null, 12, null).c(androidx.compose.animation.l0.p(z0VarB, 0.0f, 2, null)), androidx.compose.animation.l0.z(z0VarB4, aVar4.s(), false, null, 12, null).d(androidx.compose.animation.l0.r(z0VarB2, 0.0f, 2, null)), null, androidx.compose.runtime.internal.a0.e(1905252304, true, new b(function23, j11), h0Var, 54), h0Var, 196656, 16);
            h0Var.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Chip.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28769a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.text.v4 f28770b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f28771c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28772d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28773e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ e5 f28774f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f28775g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ float f28776h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.g8 f28777i;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.ui.text.v4 v4Var, long j10, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, e5 e5Var, boolean z10, float f10, androidx.compose.foundation.layout.g8 g8Var) {
            this.f28769a = function2;
            this.f28770b = v4Var;
            this.f28771c = j10;
            this.f28772d = function22;
            this.f28773e = function23;
            this.f28774f = e5Var;
            this.f28775g = z10;
            this.f28776h = f10;
            this.f28777i = g8Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-70915349, i10, -1, "androidx.compose.material3.Chip.<anonymous> (Chip.kt:1970)");
            }
            x5.y(this.f28769a, this.f28770b, this.f28771c, this.f28772d, null, this.f28773e, this.f28774f.m(this.f28775g), this.f28774f.n(this.f28775g), this.f28776h, this.f28777i, h0Var, 24576);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Chip.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nChip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipKt$ChipContent$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,2969:1\n1282#2,6:2970\n79#3,6:2976\n86#3,3:2991\n89#3,2:3000\n79#3,6:3012\n86#3,3:3027\n89#3,2:3036\n93#3:3041\n79#3,6:3050\n86#3,3:3065\n89#3,2:3074\n93#3:3079\n79#3,6:3090\n86#3,3:3105\n89#3,2:3114\n93#3:3119\n93#3:3123\n347#4,9:2982\n356#4:3002\n347#4,9:3018\n356#4,3:3038\n347#4,9:3056\n356#4,3:3076\n347#4,9:3096\n356#4,3:3116\n357#4,2:3121\n4206#5,6:2994\n4206#5,6:3030\n4206#5,6:3068\n4206#5,6:3108\n70#6:3003\n68#6,8:3004\n77#6:3042\n70#6:3081\n68#6,8:3082\n77#6:3120\n113#7:3043\n99#8,6:3044\n106#8:3080\n*S KotlinDebug\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipKt$ChipContent$1\n*L\n2094#1:2970,6\n2058#1:2976,6\n2058#1:2991,3\n2058#1:3000,2\n2062#1:3012,6\n2062#1:3027,3\n2062#1:3036,2\n2062#1:3041\n2074#1:3050,6\n2074#1:3065,3\n2074#1:3074,2\n2074#1:3079\n2082#1:3090,6\n2082#1:3105,3\n2082#1:3114,2\n2082#1:3119\n2058#1:3123\n2058#1:2982,9\n2058#1:3002\n2062#1:3018,9\n2062#1:3038,3\n2074#1:3056,9\n2074#1:3076,3\n2082#1:3096,9\n2082#1:3116,3\n2058#1:3121,2\n2058#1:2994,6\n2062#1:3030,6\n2074#1:3068,6\n2082#1:3108,6\n2062#1:3003\n2062#1:3004,8\n2062#1:3042\n2082#1:3081\n2082#1:3082,8\n2082#1:3120\n2076#1:3043\n2074#1:3044,6\n2074#1:3080\n*E\n"})
    static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f28778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.g8 f28779b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28780c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28781d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28782e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f28783f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28784g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ long f28785h;

        /* JADX WARN: Multi-variable type inference failed */
        c(float f10, androidx.compose.foundation.layout.g8 g8Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, long j10, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, long j11) {
            this.f28778a = f10;
            this.f28779b = g8Var;
            this.f28780c = function2;
            this.f28781d = function22;
            this.f28782e = function23;
            this.f28783f = j10;
            this.f28784g = function24;
            this.f28785h = j11;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            g.a aVar;
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-2130105544, i10, -1, "androidx.compose.material3.ChipContent.<anonymous> (Chip.kt:2057)");
            }
            g0.a aVar2 = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarQ = androidx.compose.foundation.layout.d8.q(androidx.compose.foundation.layout.u9.b(aVar2, 0.0f, this.f28778a, 1, null), this.f28779b);
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new a6();
                h0Var.h0(objR0);
            }
            a6 a6Var = (a6) objR0;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f28780c;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function22 = this.f28781d;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function23 = this.f28782e;
            long j10 = this.f28783f;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function24 = this.f28784g;
            long j11 = this.f28785h;
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarQ);
            g.a aVar3 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar3.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            androidx.compose.runtime.q9.o(h0Var, a6Var, aVar3.f());
            androidx.compose.runtime.q9.o(h0Var, z0VarU, aVar3.h());
            Function2<androidx.compose.ui.node.g, Integer, Unit> function2C = aVar3.c();
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2C);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar3.g());
            if (function2 == null && function22 == null) {
                h0Var.N(-410471693);
                h0Var.J();
                aVar = aVar3;
            } else {
                h0Var.N(-410987750);
                androidx.compose.ui.g0 g0VarB = androidx.compose.ui.layout.n0.b(aVar2, "leadingIcon");
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.i(), false);
                int iJ2 = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU2 = h0Var.u();
                androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0Var, g0VarB);
                Function0<androidx.compose.ui.node.g> function0B2 = aVar3.b();
                if (h0Var.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0Var.A();
                if (h0Var.Y()) {
                    h0Var.z0(function0B2);
                } else {
                    h0Var.v();
                }
                Function2 function2A = androidx.compose.material.n.a(aVar3, h0Var, f1VarK, h0Var, z0VarU2);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ2))) {
                    androidx.compose.material.o.a(iJ2, h0Var, iJ2, function2A);
                }
                androidx.compose.runtime.q9.o(h0Var, g0VarN2, aVar3.g());
                aVar = aVar3;
                Function2 function2G0 = x5.g0(function2, function22, j10, h0Var, 0);
                if (function2G0 != null) {
                    h0Var.N(-1737425918);
                    function2G0.invoke(h0Var, 0);
                    h0Var.J();
                } else {
                    h0Var.N(-1737349038);
                    h0Var.J();
                }
                h0Var.y();
                h0Var.J();
            }
            androidx.compose.ui.g0 g0VarT = androidx.compose.foundation.layout.d8.t(androidx.compose.ui.layout.n0.b(aVar2, "label"), x5.f28749a, 0);
            t.e eVarW = androidx.compose.foundation.layout.t.f10416a.w();
            e.a aVar4 = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(eVarW, aVar4.q(), h0Var, 54);
            int iJ3 = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU3 = h0Var.u();
            androidx.compose.ui.g0 g0VarN3 = androidx.compose.ui.n.n(h0Var, g0VarT);
            Function0<androidx.compose.ui.node.g> function0B3 = aVar.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B3);
            } else {
                h0Var.v();
            }
            Function2 function2A2 = androidx.compose.material.n.a(aVar, h0Var, f1VarE, h0Var, z0VarU3);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ3))) {
                androidx.compose.material.o.a(iJ3, h0Var, iJ3, function2A2);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN3, aVar.g());
            function24.invoke(h0Var, 0);
            h0Var.y();
            if (function23 != null) {
                h0Var.N(-410073157);
                androidx.compose.ui.g0 g0VarB2 = androidx.compose.ui.layout.n0.b(aVar2, "trailingIcon");
                androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(aVar4.i(), false);
                int iJ4 = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU4 = h0Var.u();
                androidx.compose.ui.g0 g0VarN4 = androidx.compose.ui.n.n(h0Var, g0VarB2);
                Function0<androidx.compose.ui.node.g> function0B4 = aVar.b();
                if (h0Var.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0Var.A();
                if (h0Var.Y()) {
                    h0Var.z0(function0B4);
                } else {
                    h0Var.v();
                }
                Function2 function2A3 = androidx.compose.material.n.a(aVar, h0Var, f1VarK2, h0Var, z0VarU4);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ4))) {
                    androidx.compose.material.o.a(iJ4, h0Var, iJ4, function2A3);
                }
                androidx.compose.runtime.q9.o(h0Var, g0VarN4, aVar.g());
                Function2 function2I0 = x5.i0(function23, j11, h0Var, 0);
                if (function2I0 != null) {
                    h0Var.N(1073690090);
                    ((androidx.compose.runtime.internal.z) function2I0).invoke(h0Var, 0);
                    h0Var.J();
                } else {
                    h0Var.N(1073767931);
                    h0Var.J();
                }
                h0Var.y();
                h0Var.J();
            } else {
                h0Var.N(-409588813);
                h0Var.J();
            }
            h0Var.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Chip.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nChip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipKt$InputChip$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2969:1\n1282#2,6:2970\n70#3:2976\n68#3,8:2977\n77#3:3015\n79#4,6:2985\n86#4,3:3000\n89#4,2:3009\n93#4:3014\n347#5,9:2991\n356#5,3:3011\n4206#6,6:3003\n*S KotlinDebug\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipKt$InputChip$1\n*L\n657#1:2970,6\n655#1:2976\n655#1:2977,8\n655#1:3015\n655#1:2985,6\n655#1:3000,3\n655#1:3009,2\n655#1:3014\n655#1:2991,9\n655#1:3011,3\n655#1:3003,6\n*E\n"})
    static final class d implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f28786a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f28787b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28788c;

        /* JADX WARN: Multi-variable type inference failed */
        d(float f10, androidx.compose.ui.graphics.j5 j5Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f28786a = f10;
            this.f28787b = j5Var;
            this.f28788c = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit h(float f10, androidx.compose.ui.graphics.j5 j5Var, androidx.compose.ui.graphics.j3 j3Var) {
            j3Var.setAlpha(f10);
            j3Var.Y4(j5Var);
            j3Var.Q(true);
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void e(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-570452295, i10, -1, "androidx.compose.material3.InputChip.<anonymous> (Chip.kt:654)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            boolean zR = h0Var.R(this.f28786a) | h0Var.M(this.f28787b);
            final float f10 = this.f28786a;
            final androidx.compose.ui.graphics.j5 j5Var = this.f28787b;
            Object objR0 = h0Var.r0();
            if (zR || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material3.y5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return x5.d.h(f10, j5Var, (androidx.compose.ui.graphics.j3) obj);
                    }
                };
                h0Var.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarC = androidx.compose.ui.graphics.i3.c(aVar, (Function1) objR0);
            androidx.compose.ui.e eVarI = androidx.compose.ui.e.f31990a.i();
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f28788c;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(eVarI, false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarC);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            if (androidx.compose.material.sb.a(function2, h0Var, androidx.compose.material.j.a(aVar2, h0Var, g0VarN, 0))) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            e(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Chip.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class e implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ vw f28789a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f28790b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f28791c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28792d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.text.v4 f28793e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28794f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28795g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28796h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ float f28797i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.g8 f28798j;

        /* JADX WARN: Multi-variable type inference failed */
        e(vw vwVar, boolean z10, boolean z11, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.ui.text.v4 v4Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, float f10, androidx.compose.foundation.layout.g8 g8Var) {
            this.f28789a = vwVar;
            this.f28790b = z10;
            this.f28791c = z11;
            this.f28792d = function2;
            this.f28793e = v4Var;
            this.f28794f = function22;
            this.f28795g = function23;
            this.f28796h = function24;
            this.f28797i = f10;
            this.f28798j = g8Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-990050154, i10, -1, "androidx.compose.material3.SelectableChip.<anonymous> (Chip.kt:2019)");
            }
            x5.r(this.f28792d, this.f28793e, this.f28789a.d(this.f28790b, this.f28791c), this.f28794f, this.f28795g, this.f28796h, this.f28789a.e(this.f28790b, this.f28791c), this.f28789a.f(this.f28790b, this.f28791c), this.f28797i, this.f28798j, h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Chip.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class f implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f28799a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28800b;

        /* JADX WARN: Multi-variable type inference failed */
        f(long j10, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f28799a = j10;
            this.f28800b = function2;
        }

        @androidx.compose.runtime.q
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-237350650, i10, -1, "androidx.compose.material3.leadingContent.<anonymous> (Chip.kt:2216)");
            }
            androidx.compose.runtime.y0.f(f7.a().e(androidx.compose.ui.graphics.h2.n(this.f28799a)), this.f28800b, h0Var, androidx.compose.runtime.h6.f30453i);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Chip.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class g implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f28801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f28802b;

        /* JADX WARN: Multi-variable type inference failed */
        g(long j10, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f28801a = j10;
            this.f28802b = function2;
        }

        @androidx.compose.runtime.q
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-566924201, i10, -1, "androidx.compose.material3.trailingContent.<anonymous> (Chip.kt:2233)");
            }
            androidx.compose.runtime.y0.f(f7.a().e(androidx.compose.ui.graphics.h2.n(this.f28801a)), this.f28802b, h0Var, androidx.compose.runtime.h6.f30453i);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    static {
        float f10 = 8;
        f28749a = f10;
        f28750b = androidx.compose.foundation.layout.d8.h(f10, 0.0f, 2, null);
        f28751c = androidx.compose.foundation.layout.d8.h(f10, 0.0f, 2, null);
        f28752d = androidx.compose.foundation.layout.d8.h(f10, 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.n.f35988b.getClass();
        androidx.compose.ui.semantics.h0.U1(k0Var, androidx.compose.ui.semantics.n.f35989c);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(androidx.compose.ui.g0 g0Var, Function0 function0, boolean z10, Function2 function2, androidx.compose.ui.text.v4 v4Var, long j10, Function2 function22, Function2 function23, androidx.compose.ui.graphics.j5 j5Var, e5 e5Var, f5 f5Var, androidx.compose.foundation.l1 l1Var, float f10, androidx.compose.foundation.layout.g8 g8Var, androidx.compose.foundation.interaction.j jVar, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        x(g0Var, function0, z10, function2, v4Var, j10, function22, function23, j5Var, e5Var, f5Var, l1Var, f10, g8Var, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11));
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0108  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][_][_]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void C(@qd.l final Function0<Unit> function0, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m e5 e5Var, @qd.m f5 f5Var, @qd.m androidx.compose.foundation.l1 l1Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        boolean z11;
        int i15;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        int i16;
        e5 e5VarF;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        final f5 f5Var2;
        final androidx.compose.foundation.interaction.j jVar2;
        final boolean z12;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final e5 e5Var2;
        final androidx.compose.ui.g0 g0Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        final androidx.compose.foundation.l1 l1Var2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.graphics.j5 j5VarM;
        int i23;
        androidx.compose.ui.g0 g0Var4;
        int i24;
        int i25;
        f5 f5VarH;
        int i26;
        androidx.compose.ui.graphics.j5 j5Var3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        androidx.compose.foundation.interaction.j jVar3;
        f5 f5Var3;
        androidx.compose.foundation.l1 l1Var3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        androidx.compose.ui.g0 g0Var5;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(2028863105);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (h0VarA0.t0(function0) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
            function24 = function2;
        } else {
            function24 = function2;
            if ((i10 & 48) == 0) {
                i13 |= h0VarA0.t0(function24) ? 32 : 16;
            }
        }
        int i27 = i12 & 4;
        if (i27 != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i14 = i12 & 8;
            if (i14 == 0) {
                i13 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z11 = z10;
                    i13 |= h0VarA0.P(z11) ? 2048 : 1024;
                }
                i15 = i12 & 16;
                if (i15 != 0) {
                    i13 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        function25 = function22;
                        i13 |= h0VarA0.t0(function25) ? 16384 : 8192;
                    }
                    i16 = i12 & 32;
                    if (i16 == 0) {
                        i13 |= n.c.f61245m;
                    } else if ((i10 & n.c.f61245m) == 0) {
                        i13 |= h0VarA0.t0(function23) ? 131072 : 65536;
                    }
                    if ((i10 & 1572864) == 0) {
                        i13 |= ((i12 & 64) == 0 && h0VarA0.M(j5Var)) ? 1048576 : 524288;
                    }
                    if ((i10 & 12582912) != 0) {
                        if ((i12 & 128) == 0) {
                            e5VarF = e5Var;
                            int i28 = h0VarA0.M(e5VarF) ? 8388608 : 4194304;
                            i13 |= i28;
                        } else {
                            e5VarF = e5Var;
                        }
                        i13 |= i28;
                    } else {
                        e5VarF = e5Var;
                    }
                    if ((i10 & 100663296) == 0) {
                        i13 |= ((i12 & 256) == 0 && h0VarA0.M(f5Var)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    i17 = i12 & 512;
                    if (i17 != 0) {
                        if ((i10 & 805306368) == 0) {
                            i18 = i17;
                            i13 |= h0VarA0.M(l1Var) ? 536870912 : 268435456;
                        }
                        i19 = i12 & 1024;
                        if (i19 != 0) {
                            i20 = i19;
                            i21 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            i20 = i19;
                            i21 = i11 | (h0VarA0.M(jVar) ? 4 : 2);
                        } else {
                            i20 = i19;
                            i21 = i11;
                        }
                        i22 = i13;
                        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i22 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var6 = i27 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                boolean z13 = i14 == 0 ? z11 : true;
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210 = i15 != 0 ? null : function25;
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211 = i16 != 0 ? null : function23;
                                if ((i12 & 64) != 0) {
                                    i23 = i22 & (-3670017);
                                    j5VarM = d2.f21314a.m(h0VarA0, 6);
                                } else {
                                    j5VarM = j5Var;
                                    i23 = i22;
                                }
                                if ((i12 & 128) != 0) {
                                    e5VarF = d2.f21314a.f(h0VarA0, 6);
                                    i23 &= -29360129;
                                }
                                e5 e5Var3 = e5VarF;
                                int i29 = i23;
                                if ((i12 & 256) != 0) {
                                    g0Var4 = g0Var6;
                                    i25 = i21;
                                    i24 = 6;
                                    f5VarH = d2.f21314a.h(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, h0VarA0, 1572864, 63);
                                    i26 = i29 & (-234881025);
                                } else {
                                    g0Var4 = g0Var6;
                                    i24 = 6;
                                    i25 = i21;
                                    f5VarH = f5Var;
                                    i26 = i29;
                                }
                                androidx.compose.foundation.l1 l1Var4 = i18 != 0 ? null : l1Var;
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212 = function210;
                                j5Var3 = j5VarM;
                                function28 = function212;
                                if (i20 != 0) {
                                    f5Var3 = f5VarH;
                                    l1Var3 = l1Var4;
                                    z11 = z13;
                                    e5VarF = e5Var3;
                                    jVar3 = null;
                                    function29 = function211;
                                } else {
                                    jVar3 = jVar;
                                    f5Var3 = f5VarH;
                                    l1Var3 = l1Var4;
                                    function29 = function211;
                                    z11 = z13;
                                    e5VarF = e5Var3;
                                }
                                g0Var5 = g0Var4;
                            } else {
                                h0VarA0.E();
                                int i30 = (i12 & 64) != 0 ? i22 & (-3670017) : i22;
                                if ((i12 & 128) != 0) {
                                    i30 &= -29360129;
                                }
                                if ((i12 & 256) != 0) {
                                    i30 &= -234881025;
                                }
                                int i31 = i21;
                                i26 = i30;
                                i25 = i31;
                                function29 = function23;
                                j5Var3 = j5Var;
                                f5Var3 = f5Var;
                                l1Var3 = l1Var;
                                jVar3 = jVar;
                                i24 = 6;
                                g0Var5 = g0Var2;
                                function28 = function25;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(2028863105, i26, i25, "androidx.compose.material3.ElevatedAssistChip (Chip.kt:305)");
                            }
                            int i32 = i26 << 6;
                            int i33 = i26 >> 24;
                            e5 e5Var4 = e5VarF;
                            boolean z14 = z11;
                            x(g0Var5, function0, z14, function24, ma0.e(c0.g.f67105a.F(), h0VarA0, i24), e5VarF.l(z11), function28, function29, j5Var3, e5Var4, f5Var3, l1Var3, d2.f21314a.k(), f28750b, jVar3, h0VarA0, ((i26 >> 6) & 14) | ((i26 << 3) & org.objectweb.asm.w.Y1) | ((i26 >> 3) & 896) | (i32 & 7168) | (3670016 & i32) | (29360128 & i32) | (234881024 & i32) | (i32 & androidx.media3.common.z.J), (i33 & org.objectweb.asm.w.Y1) | (i33 & 14) | 3456 | ((i25 << 12) & 57344));
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            h0Var2 = h0VarA0;
                            g0Var3 = g0Var5;
                            z12 = z14;
                            function27 = function28;
                            function26 = function29;
                            j5Var2 = j5Var3;
                            e5Var2 = e5Var4;
                            f5Var2 = f5Var3;
                            l1Var2 = l1Var3;
                            jVar2 = jVar3;
                        } else {
                            h0VarA0.E();
                            function26 = function23;
                            f5Var2 = f5Var;
                            jVar2 = jVar;
                            z12 = z11;
                            h0Var2 = h0VarA0;
                            j5Var2 = j5Var;
                            e5Var2 = e5VarF;
                            g0Var3 = g0Var2;
                            function27 = function25;
                            l1Var2 = l1Var;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.l5
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return x5.E(function0, function2, g0Var3, z12, function27, function26, j5Var2, e5Var2, f5Var2, l1Var2, jVar2, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i13 |= 805306368;
                    i18 = i17;
                    i19 = i12 & 1024;
                    if (i19 != 0) {
                    }
                    i22 = i13;
                    if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i22 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function25 = function22;
                i16 = i12 & 32;
                if (i16 == 0) {
                }
                if ((i10 & 1572864) == 0) {
                }
                if ((i10 & 12582912) != 0) {
                }
                if ((i10 & 100663296) == 0) {
                }
                i17 = i12 & 512;
                if (i17 != 0) {
                }
                i18 = i17;
                i19 = i12 & 1024;
                if (i19 != 0) {
                }
                i22 = i13;
                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i22 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z11 = z10;
            i15 = i12 & 16;
            if (i15 != 0) {
            }
            function25 = function22;
            i16 = i12 & 32;
            if (i16 == 0) {
            }
            if ((i10 & 1572864) == 0) {
            }
            if ((i10 & 12582912) != 0) {
            }
            if ((i10 & 100663296) == 0) {
            }
            i17 = i12 & 512;
            if (i17 != 0) {
            }
            i18 = i17;
            i19 = i12 & 1024;
            if (i19 != 0) {
            }
            i22 = i13;
            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i22 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i14 = i12 & 8;
        if (i14 == 0) {
        }
        z11 = z10;
        i15 = i12 & 16;
        if (i15 != 0) {
        }
        function25 = function22;
        i16 = i12 & 32;
        if (i16 == 0) {
        }
        if ((i10 & 1572864) == 0) {
        }
        if ((i10 & 12582912) != 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        i17 = i12 & 512;
        if (i17 != 0) {
        }
        i18 = i17;
        i19 = i12 & 1024;
        if (i19 != 0) {
        }
        i22 = i13;
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i22 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:196:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0108  */
    /* JADX WARN: Type inference failed for: r5v23, types: [androidx.compose.runtime.d9] */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v35 */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with ElevatedAssistChip that take a BorderStroke instead", replaceWith = @ReplaceWith(expression = "ElevatedAssistChip(onClick, label, modifier, enabled,leadingIcon, trailingIcon, shape, colors, elevation, border, interactionSource", imports = {}))
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][_][_]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void D(final Function0 function0, final Function2 function2, androidx.compose.ui.g0 g0Var, boolean z10, Function2 function22, Function2 function23, androidx.compose.ui.graphics.j5 j5Var, e5 e5Var, f5 f5Var, d5 d5Var, androidx.compose.foundation.interaction.j jVar, androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        Function2 function24;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        boolean z11;
        int i15;
        Function2 function25;
        int i16;
        e5 e5VarF;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        final Function2 function26;
        final f5 f5Var2;
        final androidx.compose.foundation.interaction.j jVar2;
        final boolean z12;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final e5 e5Var2;
        final androidx.compose.ui.g0 g0Var3;
        final Function2 function27;
        final d5 d5Var2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.graphics.j5 j5VarM;
        int i23;
        androidx.compose.ui.g0 g0Var4;
        int i24;
        int i25;
        f5 f5VarH;
        int i26;
        androidx.compose.ui.graphics.j5 j5Var3;
        Function2 function28;
        androidx.compose.foundation.interaction.j jVar3;
        f5 f5Var3;
        d5 d5Var3;
        androidx.compose.foundation.l1 l1Var;
        Function2 function29;
        androidx.compose.ui.g0 g0Var5;
        ?? r52;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-759567147);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (h0VarA0.t0(function0) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
            function24 = function2;
        } else {
            function24 = function2;
            if ((i10 & 48) == 0) {
                i13 |= h0VarA0.t0(function24) ? 32 : 16;
            }
        }
        int i27 = i12 & 4;
        if (i27 != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i14 = i12 & 8;
            if (i14 == 0) {
                i13 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z11 = z10;
                    i13 |= h0VarA0.P(z11) ? 2048 : 1024;
                }
                i15 = i12 & 16;
                if (i15 != 0) {
                    i13 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        function25 = function22;
                        i13 |= h0VarA0.t0(function25) ? 16384 : 8192;
                    }
                    i16 = i12 & 32;
                    if (i16 == 0) {
                        i13 |= n.c.f61245m;
                    } else if ((i10 & n.c.f61245m) == 0) {
                        i13 |= h0VarA0.t0(function23) ? 131072 : 65536;
                    }
                    if ((i10 & 1572864) == 0) {
                        i13 |= ((i12 & 64) == 0 && h0VarA0.M(j5Var)) ? 1048576 : 524288;
                    }
                    if ((i10 & 12582912) != 0) {
                        if ((i12 & 128) == 0) {
                            e5VarF = e5Var;
                            int i28 = h0VarA0.M(e5VarF) ? 8388608 : 4194304;
                            i13 |= i28;
                        } else {
                            e5VarF = e5Var;
                        }
                        i13 |= i28;
                    } else {
                        e5VarF = e5Var;
                    }
                    if ((i10 & 100663296) == 0) {
                        i13 |= ((i12 & 256) == 0 && h0VarA0.M(f5Var)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    i17 = i12 & 512;
                    if (i17 != 0) {
                        if ((i10 & 805306368) == 0) {
                            i18 = i17;
                            i13 |= h0VarA0.M(d5Var) ? 536870912 : 268435456;
                        }
                        i19 = i12 & 1024;
                        if (i19 != 0) {
                            i20 = i19;
                            i21 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            i20 = i19;
                            i21 = i11 | (h0VarA0.M(jVar) ? 4 : 2);
                        } else {
                            i20 = i19;
                            i21 = i11;
                        }
                        i22 = i13;
                        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i22 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var6 = i27 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                boolean z13 = i14 == 0 ? z11 : true;
                                Function2 function210 = i15 != 0 ? null : function25;
                                Function2 function211 = i16 != 0 ? null : function23;
                                if ((i12 & 64) != 0) {
                                    i23 = i22 & (-3670017);
                                    j5VarM = d2.f21314a.m(h0VarA0, 6);
                                } else {
                                    j5VarM = j5Var;
                                    i23 = i22;
                                }
                                if ((i12 & 128) != 0) {
                                    e5VarF = d2.f21314a.f(h0VarA0, 6);
                                    i23 &= -29360129;
                                }
                                e5 e5Var3 = e5VarF;
                                int i29 = i23;
                                if ((i12 & 256) != 0) {
                                    g0Var4 = g0Var6;
                                    i25 = i21;
                                    i24 = 6;
                                    f5VarH = d2.f21314a.h(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, h0VarA0, 1572864, 63);
                                    i26 = i29 & (-234881025);
                                } else {
                                    g0Var4 = g0Var6;
                                    i24 = 6;
                                    i25 = i21;
                                    f5VarH = f5Var;
                                    i26 = i29;
                                }
                                d5 d5Var4 = i18 != 0 ? null : d5Var;
                                if (i20 != 0) {
                                    Object objR0 = h0VarA0.r0();
                                    if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR0 = androidx.compose.foundation.interaction.i.a();
                                        h0VarA0.h0(objR0);
                                    }
                                    Function2 function212 = function210;
                                    j5Var3 = j5VarM;
                                    function28 = function212;
                                    f5Var3 = f5VarH;
                                    d5Var3 = d5Var4;
                                    jVar3 = (androidx.compose.foundation.interaction.j) objR0;
                                } else {
                                    Function2 function213 = function210;
                                    j5Var3 = j5VarM;
                                    function28 = function213;
                                    jVar3 = jVar;
                                    f5Var3 = f5VarH;
                                    d5Var3 = d5Var4;
                                }
                                z11 = z13;
                                e5VarF = e5Var3;
                                l1Var = null;
                                function29 = function211;
                                g0Var5 = g0Var4;
                            } else {
                                h0VarA0.E();
                                int i30 = (i12 & 64) != 0 ? i22 & (-3670017) : i22;
                                if ((i12 & 128) != 0) {
                                    i30 &= -29360129;
                                }
                                if ((i12 & 256) != 0) {
                                    i30 &= -234881025;
                                }
                                int i31 = i21;
                                i26 = i30;
                                i25 = i31;
                                j5Var3 = j5Var;
                                f5Var3 = f5Var;
                                jVar3 = jVar;
                                i24 = 6;
                                g0Var5 = g0Var2;
                                function28 = function25;
                                l1Var = null;
                                function29 = function23;
                                d5Var3 = d5Var;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-759567147, i26, i25, "androidx.compose.material3.ElevatedAssistChip (Chip.kt:389)");
                            }
                            androidx.compose.ui.text.v4 v4VarE = ma0.e(c0.g.f67105a.F(), h0VarA0, i24);
                            long jL = e5VarF.l(z11);
                            float fK = d2.f21314a.k();
                            androidx.compose.foundation.layout.g8 g8Var = f28750b;
                            if (d5Var3 == null) {
                                h0VarA0.N(1919297975);
                                h0VarA0.J();
                                r52 = l1Var;
                            } else {
                                h0VarA0.N(200460170);
                                androidx.compose.runtime.d9 d9VarA = d5Var3.a(z11, h0VarA0, ((i26 >> 9) & 14) | ((i26 >> 24) & org.objectweb.asm.w.Y1));
                                h0VarA0.J();
                                r52 = d9VarA;
                            }
                            if (r52 != 0) {
                                l1Var = (androidx.compose.foundation.l1) r52.getValue();
                            }
                            int i32 = i26 << 6;
                            e5 e5Var4 = e5VarF;
                            boolean z14 = z11;
                            x(g0Var5, function0, z14, function24, v4VarE, jL, function28, function29, j5Var3, e5Var4, f5Var3, l1Var, fK, g8Var, jVar3, h0VarA0, ((i26 >> 6) & 14) | ((i26 << 3) & org.objectweb.asm.w.Y1) | ((i26 >> 3) & 896) | (i32 & 7168) | (3670016 & i32) | (29360128 & i32) | (234881024 & i32) | (i32 & androidx.media3.common.z.J), ((i26 >> 24) & 14) | 3456 | ((i25 << 12) & 57344));
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            d5Var2 = d5Var3;
                            h0Var2 = h0VarA0;
                            g0Var3 = g0Var5;
                            z12 = z14;
                            function27 = function28;
                            function26 = function29;
                            j5Var2 = j5Var3;
                            e5Var2 = e5Var4;
                            f5Var2 = f5Var3;
                            jVar2 = jVar3;
                        } else {
                            h0VarA0.E();
                            function26 = function23;
                            f5Var2 = f5Var;
                            jVar2 = jVar;
                            z12 = z11;
                            h0Var2 = h0VarA0;
                            j5Var2 = j5Var;
                            e5Var2 = e5VarF;
                            g0Var3 = g0Var2;
                            function27 = function25;
                            d5Var2 = d5Var;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.s5
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return x5.F(function0, function2, g0Var3, z12, function27, function26, j5Var2, e5Var2, f5Var2, d5Var2, jVar2, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i13 |= 805306368;
                    i18 = i17;
                    i19 = i12 & 1024;
                    if (i19 != 0) {
                    }
                    i22 = i13;
                    if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i22 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function25 = function22;
                i16 = i12 & 32;
                if (i16 == 0) {
                }
                if ((i10 & 1572864) == 0) {
                }
                if ((i10 & 12582912) != 0) {
                }
                if ((i10 & 100663296) == 0) {
                }
                i17 = i12 & 512;
                if (i17 != 0) {
                }
                i18 = i17;
                i19 = i12 & 1024;
                if (i19 != 0) {
                }
                i22 = i13;
                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i22 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z11 = z10;
            i15 = i12 & 16;
            if (i15 != 0) {
            }
            function25 = function22;
            i16 = i12 & 32;
            if (i16 == 0) {
            }
            if ((i10 & 1572864) == 0) {
            }
            if ((i10 & 12582912) != 0) {
            }
            if ((i10 & 100663296) == 0) {
            }
            i17 = i12 & 512;
            if (i17 != 0) {
            }
            i18 = i17;
            i19 = i12 & 1024;
            if (i19 != 0) {
            }
            i22 = i13;
            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i22 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i14 = i12 & 8;
        if (i14 == 0) {
        }
        z11 = z10;
        i15 = i12 & 16;
        if (i15 != 0) {
        }
        function25 = function22;
        i16 = i12 & 32;
        if (i16 == 0) {
        }
        if ((i10 & 1572864) == 0) {
        }
        if ((i10 & 12582912) != 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        i17 = i12 & 512;
        if (i17 != 0) {
        }
        i18 = i17;
        i19 = i12 & 1024;
        if (i19 != 0) {
        }
        i22 = i13;
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i22 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(Function0 function0, Function2 function2, androidx.compose.ui.g0 g0Var, boolean z10, Function2 function22, Function2 function23, androidx.compose.ui.graphics.j5 j5Var, e5 e5Var, f5 f5Var, androidx.compose.foundation.l1 l1Var, androidx.compose.foundation.interaction.j jVar, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        C(function0, function2, g0Var, z10, function22, function23, j5Var, e5Var, f5Var, l1Var, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(Function0 function0, Function2 function2, androidx.compose.ui.g0 g0Var, boolean z10, Function2 function22, Function2 function23, androidx.compose.ui.graphics.j5 j5Var, e5 e5Var, f5 f5Var, d5 d5Var, androidx.compose.foundation.interaction.j jVar, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        D(function0, function2, g0Var, z10, function22, function23, j5Var, e5Var, f5Var, d5Var, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:200:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0113  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][_][_]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void G(final boolean z10, @qd.l final Function0<Unit> function0, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m vw vwVar, @qd.m ww wwVar, @qd.m androidx.compose.foundation.l1 l1Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        Function0<Unit> function02;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        boolean z12;
        int i15;
        int i16;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        androidx.compose.ui.graphics.j5 j5Var2;
        vw vwVar2;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        final androidx.compose.foundation.l1 l1Var2;
        final androidx.compose.foundation.interaction.j jVar2;
        final vw vwVar3;
        final androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.h0 h0Var2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final boolean z13;
        final ww wwVar2;
        androidx.compose.runtime.o7 o7VarC0;
        int i24;
        androidx.compose.ui.graphics.j5 j5VarL;
        vw vwVarA;
        androidx.compose.ui.g0 g0Var4;
        int i25;
        int i26;
        ww wwVarC;
        int i27;
        androidx.compose.foundation.interaction.j jVar3;
        ww wwVar3;
        androidx.compose.foundation.l1 l1Var3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        int i28;
        vw vwVar4;
        int i29;
        androidx.compose.ui.g0 g0Var5;
        boolean z14;
        int i30;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1533553846);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i10 & 48) == 0) {
                i13 |= h0VarA0.t0(function02) ? 32 : 16;
            }
        }
        if ((i12 & 4) != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
            function24 = function2;
        } else {
            function24 = function2;
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                i13 |= h0VarA0.t0(function24) ? 256 : 128;
            }
        }
        int i31 = i12 & 8;
        if (i31 != 0) {
            i13 |= 3072;
        } else {
            if ((i10 & 3072) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 2048 : 1024;
            }
            i14 = i12 & 16;
            if (i14 != 0) {
                if ((i10 & 24576) == 0) {
                    z12 = z11;
                    i13 |= h0VarA0.P(z12) ? 16384 : 8192;
                }
                i15 = i12 & 32;
                if (i15 != 0) {
                    i13 |= n.c.f61245m;
                } else if ((i10 & n.c.f61245m) == 0) {
                    i13 |= h0VarA0.t0(function22) ? 131072 : 65536;
                }
                i16 = i12 & 64;
                if (i16 != 0) {
                    i13 |= 1572864;
                    function25 = function23;
                } else {
                    function25 = function23;
                    if ((i10 & 1572864) == 0) {
                        i13 |= h0VarA0.t0(function25) ? 1048576 : 524288;
                    }
                }
                if ((i10 & 12582912) == 0) {
                    if ((i12 & 128) == 0) {
                        j5Var2 = j5Var;
                        int i32 = h0VarA0.M(j5Var2) ? 8388608 : 4194304;
                        i13 |= i32;
                    } else {
                        j5Var2 = j5Var;
                    }
                    i13 |= i32;
                } else {
                    j5Var2 = j5Var;
                }
                if ((i10 & 100663296) == 0) {
                    if ((i12 & 256) == 0) {
                        vwVar2 = vwVar;
                        if (h0VarA0.M(vwVar2)) {
                            i30 = 67108864;
                        }
                        i13 |= i30;
                    } else {
                        vwVar2 = vwVar;
                    }
                    i30 = androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    i13 |= i30;
                } else {
                    vwVar2 = vwVar;
                }
                if ((i10 & 805306368) == 0) {
                    i13 |= ((i12 & 512) == 0 && h0VarA0.M(wwVar)) ? 536870912 : 268435456;
                }
                i17 = i12 & 1024;
                if (i17 != 0) {
                    i19 = i11 | 6;
                    i18 = i17;
                } else if ((i11 & 6) == 0) {
                    i18 = i17;
                    i19 = i11 | (h0VarA0.M(l1Var) ? 4 : 2);
                } else {
                    i18 = i17;
                    i19 = i11;
                }
                i20 = i12 & 2048;
                if (i20 != 0) {
                    i19 |= 48;
                    i21 = i20;
                } else if ((i11 & 48) == 0) {
                    i21 = i20;
                    i19 |= h0VarA0.M(jVar) ? 32 : 16;
                } else {
                    i21 = i20;
                }
                i22 = i19;
                i23 = i13;
                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i22 & 19) == 18) ? false : true, i23 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        androidx.compose.ui.g0 g0Var6 = i31 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        boolean z15 = i14 == 0 ? z12 : true;
                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210 = i15 != 0 ? null : function22;
                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211 = i16 != 0 ? null : function25;
                        if ((i12 & 128) != 0) {
                            i24 = i23 & (-29360129);
                            j5VarL = lg.f24700a.l(h0VarA0, 6);
                        } else {
                            i24 = i23;
                            j5VarL = j5Var2;
                        }
                        if ((i12 & 256) != 0) {
                            i24 &= -234881025;
                            vwVarA = lg.f24700a.a(h0VarA0, 6);
                        } else {
                            vwVarA = vwVar2;
                        }
                        int i33 = i24;
                        if ((i12 & 512) != 0) {
                            g0Var4 = g0Var6;
                            i26 = i22;
                            i25 = 6;
                            wwVarC = lg.f24700a.c(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, h0VarA0, 1572864, 63);
                            i27 = i33 & (-1879048193);
                        } else {
                            g0Var4 = g0Var6;
                            i25 = 6;
                            i26 = i22;
                            wwVarC = wwVar;
                            i27 = i33;
                        }
                        androidx.compose.foundation.l1 l1Var4 = i18 != 0 ? null : l1Var;
                        if (i21 != 0) {
                            wwVar3 = wwVarC;
                            l1Var3 = l1Var4;
                            function28 = function210;
                            function29 = function211;
                            i28 = 12582912;
                            jVar3 = null;
                            i29 = 1533553846;
                            g0Var5 = g0Var4;
                            z14 = z15;
                            vwVar4 = vwVarA;
                        } else {
                            jVar3 = jVar;
                            wwVar3 = wwVarC;
                            l1Var3 = l1Var4;
                            function28 = function210;
                            function29 = function211;
                            i28 = 12582912;
                            vwVar4 = vwVarA;
                            i29 = 1533553846;
                            g0Var5 = g0Var4;
                            z14 = z15;
                        }
                    } else {
                        h0VarA0.E();
                        int i34 = (i12 & 128) != 0 ? i23 & (-29360129) : i23;
                        if ((i12 & 256) != 0) {
                            i34 &= -234881025;
                        }
                        if ((i12 & 512) != 0) {
                            i34 &= -1879048193;
                        }
                        i27 = i34;
                        i26 = i22;
                        function28 = function22;
                        wwVar3 = wwVar;
                        l1Var3 = l1Var;
                        jVar3 = jVar;
                        i25 = 6;
                        function29 = function25;
                        j5VarL = j5Var2;
                        vwVar4 = vwVar2;
                        g0Var5 = g0Var2;
                        i28 = 12582912;
                        i29 = 1533553846;
                        z14 = z12;
                    }
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(i29, i27, i26, "androidx.compose.material3.ElevatedFilterChip (Chip.kt:556)");
                    }
                    androidx.compose.ui.text.v4 v4VarE = ma0.e(c0.y0.f68322a.K(), h0VarA0, i25);
                    float fJ = lg.f24700a.j();
                    androidx.compose.foundation.layout.g8 g8Var = f28751c;
                    int i35 = (i27 & 14) | i28 | ((i27 >> 6) & org.objectweb.asm.w.Y1);
                    int i36 = i27 << 3;
                    int i37 = i27 << 6;
                    int i38 = i35 | (i36 & 896) | ((i27 >> 3) & 7168) | (57344 & i37) | (i36 & 3670016) | (234881024 & i37) | (1879048192 & i37);
                    int i39 = i27 >> 24;
                    Q(z10, g0Var5, function02, z14, function24, v4VarE, function28, null, function29, j5VarL, vwVar4, wwVar3, l1Var3, fJ, g8Var, jVar3, h0VarA0, i38, (i39 & org.objectweb.asm.w.Y1) | (i39 & 14) | 27648 | ((i26 << 6) & 896) | ((i26 << 12) & org.objectweb.asm.w.f117652d));
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                    h0Var2 = h0VarA0;
                    g0Var3 = g0Var5;
                    z13 = z14;
                    function26 = function28;
                    function27 = function29;
                    j5Var3 = j5VarL;
                    vwVar3 = vwVar4;
                    wwVar2 = wwVar3;
                    l1Var2 = l1Var3;
                    jVar2 = jVar3;
                } else {
                    h0VarA0.E();
                    l1Var2 = l1Var;
                    jVar2 = jVar;
                    vwVar3 = vwVar2;
                    g0Var3 = g0Var2;
                    h0Var2 = h0VarA0;
                    function26 = function22;
                    function27 = function25;
                    j5Var3 = j5Var2;
                    z13 = z12;
                    wwVar2 = wwVar;
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.n5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return x5.H(z10, function0, function2, g0Var3, z13, function26, function27, j5Var3, vwVar3, wwVar2, l1Var2, jVar2, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i13 |= 24576;
            z12 = z11;
            i15 = i12 & 32;
            if (i15 != 0) {
            }
            i16 = i12 & 64;
            if (i16 != 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            if ((i10 & 100663296) == 0) {
            }
            if ((i10 & 805306368) == 0) {
            }
            i17 = i12 & 1024;
            if (i17 != 0) {
            }
            i20 = i12 & 2048;
            if (i20 != 0) {
            }
            i22 = i19;
            i23 = i13;
            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i22 & 19) == 18) ? false : true, i23 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i14 = i12 & 16;
        if (i14 != 0) {
        }
        z12 = z11;
        i15 = i12 & 32;
        if (i15 != 0) {
        }
        i16 = i12 & 64;
        if (i16 != 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        if ((i10 & 805306368) == 0) {
        }
        i17 = i12 & 1024;
        if (i17 != 0) {
        }
        i20 = i12 & 2048;
        if (i20 != 0) {
        }
        i22 = i19;
        i23 = i13;
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i22 & 19) == 18) ? false : true, i23 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(boolean z10, Function0 function0, Function2 function2, androidx.compose.ui.g0 g0Var, boolean z11, Function2 function22, Function2 function23, androidx.compose.ui.graphics.j5 j5Var, vw vwVar, ww wwVar, androidx.compose.foundation.l1 l1Var, androidx.compose.foundation.interaction.j jVar, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        G(z10, function0, function2, g0Var, z11, function22, function23, j5Var, vwVar, wwVar, l1Var, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:174:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fb  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][_]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void I(@qd.l final Function0<Unit> function0, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m e5 e5Var, @qd.m f5 f5Var, @qd.m androidx.compose.foundation.l1 l1Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function0<Unit> function02;
        int i12;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        final androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z11;
        int i14;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        androidx.compose.ui.graphics.j5 j5Var2;
        e5 e5Var2;
        int i15;
        f5 f5VarC;
        int i16;
        int i17;
        int i18;
        int i19;
        androidx.compose.foundation.interaction.j jVar2;
        int i20;
        final boolean z12;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final e5 e5Var3;
        final f5 f5Var2;
        final androidx.compose.foundation.l1 l1Var2;
        final androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var3;
        int i21;
        androidx.compose.ui.graphics.j5 j5VarG;
        e5 e5VarA;
        int i22;
        androidx.compose.foundation.interaction.j jVar4;
        androidx.compose.ui.graphics.j5 j5Var4;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        androidx.compose.foundation.l1 l1Var3;
        int i23;
        f5 f5Var3;
        boolean z13;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-894435833);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(function02) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            function23 = function2;
        } else {
            function23 = function2;
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.t0(function23) ? 32 : 16;
            }
        }
        int i24 = i11 & 4;
        if (i24 != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 2048 : 1024;
                }
                i14 = i11 & 16;
                if (i14 != 0) {
                    i12 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        function24 = function22;
                        i12 |= h0VarA0.t0(function24) ? 16384 : 8192;
                    }
                    if ((196608 & i10) != 0) {
                        if ((i11 & 32) == 0) {
                            j5Var2 = j5Var;
                            int i25 = h0VarA0.M(j5Var2) ? 131072 : 65536;
                            i12 |= i25;
                        } else {
                            j5Var2 = j5Var;
                        }
                        i12 |= i25;
                    } else {
                        j5Var2 = j5Var;
                    }
                    if ((1572864 & i10) != 0) {
                        if ((i11 & 64) == 0) {
                            e5Var2 = e5Var;
                            int i26 = h0VarA0.M(e5Var2) ? 1048576 : 524288;
                            i12 |= i26;
                        } else {
                            e5Var2 = e5Var;
                        }
                        i12 |= i26;
                    } else {
                        e5Var2 = e5Var;
                    }
                    if ((i10 & 12582912) != 0) {
                        i15 = 12582912;
                        if ((i11 & 128) == 0) {
                            f5VarC = f5Var;
                            int i27 = h0VarA0.M(f5VarC) ? 8388608 : 4194304;
                            i12 |= i27;
                        } else {
                            f5VarC = f5Var;
                        }
                        i12 |= i27;
                    } else {
                        i15 = 12582912;
                        f5VarC = f5Var;
                    }
                    i16 = i11 & 256;
                    if (i16 == 0) {
                        i12 |= 100663296;
                    } else {
                        if ((i10 & 100663296) == 0) {
                            i17 = i24;
                            i12 |= h0VarA0.M(l1Var) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i18 = i11 & 512;
                        if (i18 == 0) {
                            if ((i10 & 805306368) == 0) {
                                i19 = i18;
                                jVar2 = jVar;
                                i12 |= h0VarA0.M(jVar2) ? 536870912 : 268435456;
                            }
                            i20 = i12;
                            if (h0VarA0.r((i12 & 306783379) == 306783378, i20 & 1)) {
                                h0VarA0.E();
                                z12 = z11;
                                function25 = function24;
                                h0Var2 = h0VarA0;
                                j5Var3 = j5Var2;
                                e5Var3 = e5Var2;
                                f5Var2 = f5VarC;
                                l1Var2 = l1Var;
                                jVar3 = jVar;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    g0Var3 = i17 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                    boolean z14 = i13 == 0 ? z11 : true;
                                    Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27 = i14 != 0 ? null : function24;
                                    if ((i11 & 32) != 0) {
                                        i21 = i20 & (-458753);
                                        j5VarG = q10.f26276a.g(h0VarA0, 6);
                                    } else {
                                        i21 = i20;
                                        j5VarG = j5Var2;
                                    }
                                    if ((i11 & 64) != 0) {
                                        i21 &= -3670017;
                                        e5VarA = q10.f26276a.a(h0VarA0, 6);
                                    } else {
                                        e5VarA = e5Var2;
                                    }
                                    int i28 = i21;
                                    if ((i11 & 128) != 0) {
                                        i28 &= -29360129;
                                        i22 = 6;
                                        f5VarC = q10.f26276a.c(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, h0VarA0, 1572864, 63);
                                    } else {
                                        i22 = 6;
                                    }
                                    androidx.compose.foundation.l1 l1Var4 = i16 != 0 ? null : l1Var;
                                    jVar4 = i19 != 0 ? null : jVar;
                                    j5Var4 = j5VarG;
                                    e5Var2 = e5VarA;
                                    function26 = function27;
                                    l1Var3 = l1Var4;
                                    i23 = i28;
                                    f5Var3 = f5VarC;
                                    z13 = z14;
                                } else {
                                    h0VarA0.E();
                                    if ((i11 & 32) != 0) {
                                        i20 &= -458753;
                                    }
                                    if ((i11 & 64) != 0) {
                                        i20 &= -3670017;
                                    }
                                    if ((i11 & 128) != 0) {
                                        i20 &= -29360129;
                                    }
                                    l1Var3 = l1Var;
                                    jVar4 = jVar2;
                                    g0Var3 = g0Var2;
                                    function26 = function24;
                                    j5Var4 = j5Var2;
                                    f5Var3 = f5VarC;
                                    i22 = 6;
                                    z13 = z11;
                                    i23 = i20;
                                }
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(-894435833, i23, -1, "androidx.compose.material3.ElevatedSuggestionChip (Chip.kt:899)");
                                }
                                androidx.compose.ui.text.v4 v4VarE = ma0.e(c0.x2.f68280a.D(), h0VarA0, i22);
                                long jL = e5Var2.l(z13);
                                float fE = q10.f26276a.e();
                                androidx.compose.foundation.layout.g8 g8Var = f28752d;
                                int i29 = i23 << 6;
                                int i30 = ((i23 >> 6) & 14) | i15 | ((i23 << 3) & org.objectweb.asm.w.Y1) | ((i23 >> 3) & 896) | (i29 & 7168) | (i29 & 3670016);
                                int i31 = i23 << 9;
                                int i32 = i30 | (234881024 & i31) | (i31 & androidx.media3.common.z.J);
                                int i33 = i23 >> 21;
                                e5 e5Var4 = e5Var2;
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28 = function23;
                                androidx.compose.ui.g0 g0Var4 = g0Var3;
                                x(g0Var4, function02, z13, function28, v4VarE, jL, function26, null, j5Var4, e5Var4, f5Var3, l1Var3, fE, g8Var, jVar4, h0VarA0, i32, (i33 & org.objectweb.asm.w.Y1) | (i33 & 14) | 3456 | ((i23 >> 15) & 57344));
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                h0Var2 = h0VarA0;
                                g0Var2 = g0Var4;
                                z12 = z13;
                                function25 = function26;
                                j5Var3 = j5Var4;
                                e5Var3 = e5Var4;
                                f5Var2 = f5Var3;
                                l1Var2 = l1Var3;
                                jVar3 = jVar4;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.v5
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return x5.K(function0, function2, g0Var2, z12, function25, j5Var3, e5Var3, f5Var2, l1Var2, jVar3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i12 |= 805306368;
                        i19 = i18;
                        jVar2 = jVar;
                        i20 = i12;
                        if (h0VarA0.r((i12 & 306783379) == 306783378, i20 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i17 = i24;
                    i18 = i11 & 512;
                    if (i18 == 0) {
                    }
                    i19 = i18;
                    jVar2 = jVar;
                    i20 = i12;
                    if (h0VarA0.r((i12 & 306783379) == 306783378, i20 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                function24 = function22;
                if ((196608 & i10) != 0) {
                }
                if ((1572864 & i10) != 0) {
                }
                if ((i10 & 12582912) != 0) {
                }
                i16 = i11 & 256;
                if (i16 == 0) {
                }
                i17 = i24;
                i18 = i11 & 512;
                if (i18 == 0) {
                }
                i19 = i18;
                jVar2 = jVar;
                i20 = i12;
                if (h0VarA0.r((i12 & 306783379) == 306783378, i20 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z11 = z10;
            i14 = i11 & 16;
            if (i14 != 0) {
            }
            function24 = function22;
            if ((196608 & i10) != 0) {
            }
            if ((1572864 & i10) != 0) {
            }
            if ((i10 & 12582912) != 0) {
            }
            i16 = i11 & 256;
            if (i16 == 0) {
            }
            i17 = i24;
            i18 = i11 & 512;
            if (i18 == 0) {
            }
            i19 = i18;
            jVar2 = jVar;
            i20 = i12;
            if (h0VarA0.r((i12 & 306783379) == 306783378, i20 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        z11 = z10;
        i14 = i11 & 16;
        if (i14 != 0) {
        }
        function24 = function22;
        if ((196608 & i10) != 0) {
        }
        if ((1572864 & i10) != 0) {
        }
        if ((i10 & 12582912) != 0) {
        }
        i16 = i11 & 256;
        if (i16 == 0) {
        }
        i17 = i24;
        i18 = i11 & 512;
        if (i18 == 0) {
        }
        i19 = i18;
        jVar2 = jVar;
        i20 = i12;
        if (h0VarA0.r((i12 & 306783379) == 306783378, i20 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fb  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with ElevatedSuggestionChip that take a BorderStroke instead", replaceWith = @ReplaceWith(expression = "ElevatedSuggestionChip(onClick, label, modifier, enabled, icon, shape, colors, elevation, border, interactionSource", imports = {}))
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][_]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void J(final Function0 function0, final Function2 function2, androidx.compose.ui.g0 g0Var, boolean z10, Function2 function22, androidx.compose.ui.graphics.j5 j5Var, e5 e5Var, f5 f5Var, d5 d5Var, androidx.compose.foundation.interaction.j jVar, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function0 function02;
        int i12;
        Function2 function23;
        final androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z11;
        int i14;
        Function2 function24;
        androidx.compose.ui.graphics.j5 j5Var2;
        e5 e5Var2;
        int i15;
        f5 f5VarC;
        int i16;
        int i17;
        int i18;
        int i19;
        androidx.compose.foundation.interaction.j jVar2;
        int i20;
        final boolean z12;
        final Function2 function25;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final e5 e5Var3;
        final f5 f5Var2;
        final d5 d5Var2;
        final androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var3;
        int i21;
        androidx.compose.ui.graphics.j5 j5VarG;
        e5 e5VarA;
        int i22;
        d5 d5Var3;
        androidx.compose.foundation.interaction.j jVar4;
        Function2 function26;
        androidx.compose.ui.graphics.j5 j5Var4;
        int i23;
        f5 f5Var3;
        boolean z13;
        androidx.compose.runtime.d9 d9VarA;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1306662363);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(function02) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            function23 = function2;
        } else {
            function23 = function2;
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.t0(function23) ? 32 : 16;
            }
        }
        int i24 = i11 & 4;
        if (i24 != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 2048 : 1024;
                }
                i14 = i11 & 16;
                if (i14 != 0) {
                    i12 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        function24 = function22;
                        i12 |= h0VarA0.t0(function24) ? 16384 : 8192;
                    }
                    if ((196608 & i10) != 0) {
                        if ((i11 & 32) == 0) {
                            j5Var2 = j5Var;
                            int i25 = h0VarA0.M(j5Var2) ? 131072 : 65536;
                            i12 |= i25;
                        } else {
                            j5Var2 = j5Var;
                        }
                        i12 |= i25;
                    } else {
                        j5Var2 = j5Var;
                    }
                    if ((1572864 & i10) != 0) {
                        if ((i11 & 64) == 0) {
                            e5Var2 = e5Var;
                            int i26 = h0VarA0.M(e5Var2) ? 1048576 : 524288;
                            i12 |= i26;
                        } else {
                            e5Var2 = e5Var;
                        }
                        i12 |= i26;
                    } else {
                        e5Var2 = e5Var;
                    }
                    if ((i10 & 12582912) != 0) {
                        i15 = 12582912;
                        if ((i11 & 128) == 0) {
                            f5VarC = f5Var;
                            int i27 = h0VarA0.M(f5VarC) ? 8388608 : 4194304;
                            i12 |= i27;
                        } else {
                            f5VarC = f5Var;
                        }
                        i12 |= i27;
                    } else {
                        i15 = 12582912;
                        f5VarC = f5Var;
                    }
                    i16 = i11 & 256;
                    if (i16 == 0) {
                        i12 |= 100663296;
                    } else {
                        if ((i10 & 100663296) == 0) {
                            i17 = i24;
                            i12 |= h0VarA0.M(d5Var) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i18 = i11 & 512;
                        if (i18 == 0) {
                            if ((i10 & 805306368) == 0) {
                                i19 = i18;
                                jVar2 = jVar;
                                i12 |= h0VarA0.M(jVar2) ? 536870912 : 268435456;
                            }
                            i20 = i12;
                            if (h0VarA0.r((i12 & 306783379) == 306783378, i20 & 1)) {
                                h0VarA0.E();
                                z12 = z11;
                                function25 = function24;
                                h0Var2 = h0VarA0;
                                j5Var3 = j5Var2;
                                e5Var3 = e5Var2;
                                f5Var2 = f5VarC;
                                d5Var2 = d5Var;
                                jVar3 = jVar;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    g0Var3 = i17 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                    boolean z14 = i13 == 0 ? z11 : true;
                                    Function2 function27 = i14 != 0 ? null : function24;
                                    if ((i11 & 32) != 0) {
                                        i21 = i20 & (-458753);
                                        j5VarG = q10.f26276a.g(h0VarA0, 6);
                                    } else {
                                        i21 = i20;
                                        j5VarG = j5Var2;
                                    }
                                    if ((i11 & 64) != 0) {
                                        i21 &= -3670017;
                                        e5VarA = q10.f26276a.a(h0VarA0, 6);
                                    } else {
                                        e5VarA = e5Var2;
                                    }
                                    int i28 = i21;
                                    if ((i11 & 128) != 0) {
                                        i28 &= -29360129;
                                        i22 = 6;
                                        f5VarC = q10.f26276a.c(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, h0VarA0, 1572864, 63);
                                    } else {
                                        i22 = 6;
                                    }
                                    d5Var3 = i16 != 0 ? null : d5Var;
                                    if (i19 != 0) {
                                        Object objR0 = h0VarA0.r0();
                                        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                            objR0 = androidx.compose.foundation.interaction.i.a();
                                            h0VarA0.h0(objR0);
                                        }
                                        jVar4 = (androidx.compose.foundation.interaction.j) objR0;
                                    } else {
                                        jVar4 = jVar;
                                    }
                                    function26 = function27;
                                    j5Var4 = j5VarG;
                                    e5Var2 = e5VarA;
                                    i23 = i28;
                                    f5Var3 = f5VarC;
                                    z13 = z14;
                                } else {
                                    h0VarA0.E();
                                    if ((i11 & 32) != 0) {
                                        i20 &= -458753;
                                    }
                                    if ((i11 & 64) != 0) {
                                        i20 &= -3670017;
                                    }
                                    if ((i11 & 128) != 0) {
                                        i20 &= -29360129;
                                    }
                                    jVar4 = jVar2;
                                    g0Var3 = g0Var2;
                                    function26 = function24;
                                    j5Var4 = j5Var2;
                                    f5Var3 = f5VarC;
                                    i23 = i20;
                                    i22 = 6;
                                    z13 = z11;
                                    d5Var3 = d5Var;
                                }
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(1306662363, i23, -1, "androidx.compose.material3.ElevatedSuggestionChip (Chip.kt:980)");
                                }
                                androidx.compose.ui.text.v4 v4VarE = ma0.e(c0.x2.f68280a.D(), h0VarA0, i22);
                                long jL = e5Var2.l(z13);
                                float fE = q10.f26276a.e();
                                androidx.compose.foundation.layout.g8 g8Var = f28752d;
                                if (d5Var3 == null) {
                                    h0VarA0.N(1491294513);
                                    h0VarA0.J();
                                    d9VarA = null;
                                } else {
                                    h0VarA0.N(1572126928);
                                    d9VarA = d5Var3.a(z13, h0VarA0, ((i23 >> 9) & 14) | ((i23 >> 21) & org.objectweb.asm.w.Y1));
                                    h0VarA0.J();
                                }
                                androidx.compose.foundation.l1 l1Var = d9VarA != null ? (androidx.compose.foundation.l1) d9VarA.getValue() : null;
                                int i29 = i23 << 6;
                                int i30 = ((i23 >> 6) & 14) | i15 | ((i23 << 3) & org.objectweb.asm.w.Y1) | ((i23 >> 3) & 896) | (i29 & 7168) | (i29 & 3670016);
                                int i31 = i23 << 9;
                                e5 e5Var4 = e5Var2;
                                Function2 function28 = function23;
                                androidx.compose.ui.g0 g0Var4 = g0Var3;
                                x(g0Var4, function02, z13, function28, v4VarE, jL, function26, null, j5Var4, e5Var4, f5Var3, l1Var, fE, g8Var, jVar4, h0VarA0, i30 | (234881024 & i31) | (i31 & androidx.media3.common.z.J), ((i23 >> 21) & 14) | 3456 | ((i23 >> 15) & 57344));
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                d5Var2 = d5Var3;
                                h0Var2 = h0VarA0;
                                g0Var2 = g0Var4;
                                z12 = z13;
                                function25 = function26;
                                j5Var3 = j5Var4;
                                e5Var3 = e5Var4;
                                f5Var2 = f5Var3;
                                jVar3 = jVar4;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.i5
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return x5.L(function0, function2, g0Var2, z12, function25, j5Var3, e5Var3, f5Var2, d5Var2, jVar3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i12 |= 805306368;
                        i19 = i18;
                        jVar2 = jVar;
                        i20 = i12;
                        if (h0VarA0.r((i12 & 306783379) == 306783378, i20 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i17 = i24;
                    i18 = i11 & 512;
                    if (i18 == 0) {
                    }
                    i19 = i18;
                    jVar2 = jVar;
                    i20 = i12;
                    if (h0VarA0.r((i12 & 306783379) == 306783378, i20 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                function24 = function22;
                if ((196608 & i10) != 0) {
                }
                if ((1572864 & i10) != 0) {
                }
                if ((i10 & 12582912) != 0) {
                }
                i16 = i11 & 256;
                if (i16 == 0) {
                }
                i17 = i24;
                i18 = i11 & 512;
                if (i18 == 0) {
                }
                i19 = i18;
                jVar2 = jVar;
                i20 = i12;
                if (h0VarA0.r((i12 & 306783379) == 306783378, i20 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z11 = z10;
            i14 = i11 & 16;
            if (i14 != 0) {
            }
            function24 = function22;
            if ((196608 & i10) != 0) {
            }
            if ((1572864 & i10) != 0) {
            }
            if ((i10 & 12582912) != 0) {
            }
            i16 = i11 & 256;
            if (i16 == 0) {
            }
            i17 = i24;
            i18 = i11 & 512;
            if (i18 == 0) {
            }
            i19 = i18;
            jVar2 = jVar;
            i20 = i12;
            if (h0VarA0.r((i12 & 306783379) == 306783378, i20 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        z11 = z10;
        i14 = i11 & 16;
        if (i14 != 0) {
        }
        function24 = function22;
        if ((196608 & i10) != 0) {
        }
        if ((1572864 & i10) != 0) {
        }
        if ((i10 & 12582912) != 0) {
        }
        i16 = i11 & 256;
        if (i16 == 0) {
        }
        i17 = i24;
        i18 = i11 & 512;
        if (i18 == 0) {
        }
        i19 = i18;
        jVar2 = jVar;
        i20 = i12;
        if (h0VarA0.r((i12 & 306783379) == 306783378, i20 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K(Function0 function0, Function2 function2, androidx.compose.ui.g0 g0Var, boolean z10, Function2 function22, androidx.compose.ui.graphics.j5 j5Var, e5 e5Var, f5 f5Var, androidx.compose.foundation.l1 l1Var, androidx.compose.foundation.interaction.j jVar, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        I(function0, function2, g0Var, z10, function22, j5Var, e5Var, f5Var, l1Var, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L(Function0 function0, Function2 function2, androidx.compose.ui.g0 g0Var, boolean z10, Function2 function22, androidx.compose.ui.graphics.j5 j5Var, e5 e5Var, f5 f5Var, d5 d5Var, androidx.compose.foundation.interaction.j jVar, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        J(function0, function2, g0Var, z10, function22, j5Var, e5Var, f5Var, d5Var, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:206:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0113  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][_][_]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void M(final boolean z10, @qd.l final Function0<Unit> function0, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m vw vwVar, @qd.m ww wwVar, @qd.m androidx.compose.foundation.l1 l1Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        boolean z12;
        int i13;
        Function0<Unit> function02;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        boolean z13;
        int i15;
        int i16;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        androidx.compose.ui.graphics.j5 j5Var2;
        vw vwVar2;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        final androidx.compose.foundation.l1 l1Var2;
        final androidx.compose.foundation.interaction.j jVar2;
        final vw vwVar3;
        final androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.h0 h0Var2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final boolean z14;
        final ww wwVar2;
        androidx.compose.runtime.o7 o7VarC0;
        int i22;
        androidx.compose.ui.graphics.j5 j5VarL;
        vw vwVarE;
        androidx.compose.ui.g0 g0Var4;
        int i23;
        int i24;
        ww wwVarG;
        int i25;
        androidx.compose.foundation.l1 l1VarD;
        androidx.compose.foundation.interaction.j jVar3;
        ww wwVar3;
        androidx.compose.foundation.l1 l1Var3;
        boolean z15;
        int i26;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        androidx.compose.ui.graphics.j5 j5Var4;
        vw vwVar4;
        androidx.compose.ui.g0 g0Var5;
        int i27;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1385473344);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
            z12 = z10;
        } else {
            z12 = z10;
            if ((i10 & 6) == 0) {
                i13 = (h0VarA0.P(z12) ? 4 : 2) | i10;
            } else {
                i13 = i10;
            }
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i10 & 48) == 0) {
                i13 |= h0VarA0.t0(function02) ? 32 : 16;
            }
        }
        if ((i12 & 4) != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
            function24 = function2;
        } else {
            function24 = function2;
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                i13 |= h0VarA0.t0(function24) ? 256 : 128;
            }
        }
        int i28 = i12 & 8;
        if (i28 != 0) {
            i13 |= 3072;
        } else {
            if ((i10 & 3072) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 2048 : 1024;
            }
            i14 = i12 & 16;
            if (i14 != 0) {
                if ((i10 & 24576) == 0) {
                    z13 = z11;
                    i13 |= h0VarA0.P(z13) ? 16384 : 8192;
                }
                i15 = i12 & 32;
                if (i15 != 0) {
                    i13 |= n.c.f61245m;
                } else if ((i10 & n.c.f61245m) == 0) {
                    i13 |= h0VarA0.t0(function22) ? 131072 : 65536;
                }
                i16 = i12 & 64;
                if (i16 != 0) {
                    i13 |= 1572864;
                    function25 = function23;
                } else {
                    function25 = function23;
                    if ((i10 & 1572864) == 0) {
                        i13 |= h0VarA0.t0(function25) ? 1048576 : 524288;
                    }
                }
                if ((i10 & 12582912) == 0) {
                    if ((i12 & 128) == 0) {
                        j5Var2 = j5Var;
                        int i29 = h0VarA0.M(j5Var2) ? 8388608 : 4194304;
                        i13 |= i29;
                    } else {
                        j5Var2 = j5Var;
                    }
                    i13 |= i29;
                } else {
                    j5Var2 = j5Var;
                }
                if ((i10 & 100663296) == 0) {
                    if ((i12 & 256) == 0) {
                        vwVar2 = vwVar;
                        if (h0VarA0.M(vwVar2)) {
                            i27 = 67108864;
                        }
                        i13 |= i27;
                    } else {
                        vwVar2 = vwVar;
                    }
                    i27 = androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    i13 |= i27;
                } else {
                    vwVar2 = vwVar;
                }
                if ((i10 & 805306368) == 0) {
                    i13 |= ((i12 & 512) == 0 && h0VarA0.M(wwVar)) ? 536870912 : 268435456;
                }
                if ((i11 & 6) == 0) {
                    i17 = i11 | (((i12 & 1024) == 0 && h0VarA0.M(l1Var)) ? 4 : 2);
                } else {
                    i17 = i11;
                }
                i18 = i12 & 2048;
                if (i18 != 0) {
                    i19 = i18;
                    i20 = i17 | 48;
                } else {
                    if ((i11 & 48) == 0) {
                        i19 = i18;
                        i17 |= h0VarA0.M(jVar) ? 32 : 16;
                    } else {
                        i19 = i18;
                    }
                    i20 = i17;
                }
                i21 = i13;
                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i20 & 19) == 18) ? false : true, i21 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        androidx.compose.ui.g0 g0Var6 = i28 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        boolean z16 = i14 != 0 ? true : z13;
                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210 = i15 != 0 ? null : function22;
                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211 = i16 != 0 ? null : function25;
                        if ((i12 & 128) != 0) {
                            i22 = i21 & (-29360129);
                            j5VarL = lg.f24700a.l(h0VarA0, 6);
                        } else {
                            i22 = i21;
                            j5VarL = j5Var2;
                        }
                        if ((i12 & 256) != 0) {
                            i22 &= -234881025;
                            vwVarE = lg.f24700a.e(h0VarA0, 6);
                        } else {
                            vwVarE = vwVar2;
                        }
                        int i30 = i22;
                        if ((i12 & 512) != 0) {
                            g0Var4 = g0Var6;
                            i23 = 6;
                            i24 = i19;
                            wwVarG = lg.f24700a.g(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, h0VarA0, 1572864, 63);
                            i25 = i30 & (-1879048193);
                        } else {
                            g0Var4 = g0Var6;
                            i23 = 6;
                            i24 = i19;
                            wwVarG = wwVar;
                            i25 = i30;
                        }
                        if ((i12 & 1024) != 0) {
                            l1VarD = lg.f24700a.d(z16, z12, 0L, 0L, 0L, 0L, 0.0f, 0.0f, h0VarA0, ((i25 >> 12) & 14) | 100663296 | ((i25 << 3) & org.objectweb.asm.w.Y1), 252);
                            i20 &= -15;
                        } else {
                            l1VarD = l1Var;
                        }
                        if (i24 != 0) {
                            wwVar3 = wwVarG;
                            l1Var3 = l1VarD;
                            z15 = z16;
                            i26 = i20;
                            jVar3 = null;
                        } else {
                            jVar3 = jVar;
                            wwVar3 = wwVarG;
                            l1Var3 = l1VarD;
                            z15 = z16;
                            i26 = i20;
                        }
                        function28 = function210;
                        function29 = function211;
                        j5Var4 = j5VarL;
                        vwVar4 = vwVarE;
                        g0Var5 = g0Var4;
                    } else {
                        h0VarA0.E();
                        int i31 = (i12 & 128) != 0 ? i21 & (-29360129) : i21;
                        if ((i12 & 256) != 0) {
                            i31 &= -234881025;
                        }
                        if ((i12 & 512) != 0) {
                            i31 &= -1879048193;
                        }
                        if ((i12 & 1024) != 0) {
                            i20 &= -15;
                        }
                        i25 = i31;
                        i23 = 6;
                        function28 = function22;
                        wwVar3 = wwVar;
                        l1Var3 = l1Var;
                        jVar3 = jVar;
                        function29 = function25;
                        j5Var4 = j5Var2;
                        vwVar4 = vwVar2;
                        g0Var5 = g0Var2;
                        z15 = z13;
                        i26 = i20;
                    }
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(-1385473344, i25, i26, "androidx.compose.material3.FilterChip (Chip.kt:474)");
                    }
                    int i32 = i25 << 3;
                    int i33 = i25 << 6;
                    int i34 = i25 >> 24;
                    Q(z10, g0Var5, function02, z15, function24, ma0.e(c0.y0.f68322a.K(), h0VarA0, i23), function28, null, function29, j5Var4, vwVar4, wwVar3, l1Var3, lg.f24700a.j(), f28751c, jVar3, h0VarA0, (i25 & 14) | 12582912 | ((i25 >> 6) & org.objectweb.asm.w.Y1) | (i32 & 896) | ((i25 >> 3) & 7168) | (57344 & i33) | (i32 & 3670016) | (234881024 & i33) | (1879048192 & i33), (i34 & org.objectweb.asm.w.Y1) | (i34 & 14) | 27648 | ((i26 << 6) & 896) | ((i26 << 12) & org.objectweb.asm.w.f117652d));
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                    h0Var2 = h0VarA0;
                    g0Var3 = g0Var5;
                    z14 = z15;
                    function26 = function28;
                    function27 = function29;
                    j5Var3 = j5Var4;
                    vwVar3 = vwVar4;
                    wwVar2 = wwVar3;
                    l1Var2 = l1Var3;
                    jVar2 = jVar3;
                } else {
                    h0VarA0.E();
                    l1Var2 = l1Var;
                    jVar2 = jVar;
                    vwVar3 = vwVar2;
                    g0Var3 = g0Var2;
                    h0Var2 = h0VarA0;
                    function26 = function22;
                    function27 = function25;
                    j5Var3 = j5Var2;
                    z14 = z13;
                    wwVar2 = wwVar;
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.g5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return x5.N(z10, function0, function2, g0Var3, z14, function26, function27, j5Var3, vwVar3, wwVar2, l1Var2, jVar2, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i13 |= 24576;
            z13 = z11;
            i15 = i12 & 32;
            if (i15 != 0) {
            }
            i16 = i12 & 64;
            if (i16 != 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            if ((i10 & 100663296) == 0) {
            }
            if ((i10 & 805306368) == 0) {
            }
            if ((i11 & 6) == 0) {
            }
            i18 = i12 & 2048;
            if (i18 != 0) {
            }
            i21 = i13;
            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i20 & 19) == 18) ? false : true, i21 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i14 = i12 & 16;
        if (i14 != 0) {
        }
        z13 = z11;
        i15 = i12 & 32;
        if (i15 != 0) {
        }
        i16 = i12 & 64;
        if (i16 != 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        if ((i10 & 805306368) == 0) {
        }
        if ((i11 & 6) == 0) {
        }
        i18 = i12 & 2048;
        if (i18 != 0) {
        }
        i21 = i13;
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i20 & 19) == 18) ? false : true, i21 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N(boolean z10, Function0 function0, Function2 function2, androidx.compose.ui.g0 g0Var, boolean z11, Function2 function22, Function2 function23, androidx.compose.ui.graphics.j5 j5Var, vw vwVar, ww wwVar, androidx.compose.foundation.l1 l1Var, androidx.compose.foundation.interaction.j jVar, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        M(z10, function0, function2, g0Var, z11, function22, function23, j5Var, vwVar, wwVar, l1Var, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:238:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0116  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][_][androidx.compose.ui.UiComposable][_]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void O(final boolean z10, @qd.l final Function0<Unit> function0, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m vw vwVar, @qd.m ww wwVar, @qd.m androidx.compose.foundation.l1 l1Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        boolean z12;
        int i13;
        Function0<Unit> function02;
        int i14;
        int i15;
        int i16;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        int i17;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        int i18;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        int i19;
        int i20;
        int i21;
        int i22;
        final androidx.compose.ui.g0 g0Var2;
        final boolean z13;
        final ww wwVar2;
        final androidx.compose.foundation.l1 l1Var2;
        final androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.h0 h0Var2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final vw vwVar2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.graphics.j5 j5VarE;
        vw vwVarG;
        androidx.compose.ui.g0 g0Var3;
        int i23;
        int i24;
        ww wwVarI;
        int i25;
        androidx.compose.foundation.l1 l1VarF;
        androidx.compose.foundation.interaction.j jVar3;
        ww wwVar3;
        androidx.compose.foundation.l1 l1Var3;
        boolean z14;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210;
        androidx.compose.ui.graphics.j5 j5Var3;
        vw vwVar3;
        androidx.compose.ui.g0 g0Var4;
        boolean z15;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1975409271);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
            z12 = z10;
        } else {
            z12 = z10;
            if ((i10 & 6) == 0) {
                i13 = (h0VarA0.P(z12) ? 4 : 2) | i10;
            } else {
                i13 = i10;
            }
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i10 & 48) == 0) {
                i13 |= h0VarA0.t0(function02) ? 32 : 16;
            }
        }
        if ((i12 & 4) != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                i13 |= h0VarA0.t0(function2) ? 256 : 128;
            }
            i14 = i12 & 8;
            if (i14 == 0) {
                i13 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    i13 |= h0VarA0.M(g0Var) ? 2048 : 1024;
                }
                i15 = i12 & 16;
                if (i15 == 0) {
                    if ((i10 & 24576) == 0) {
                        i13 |= h0VarA0.P(z11) ? 16384 : 8192;
                    }
                    i16 = i12 & 32;
                    if (i16 == 0) {
                        i13 |= n.c.f61245m;
                        function25 = function22;
                    } else {
                        function25 = function22;
                        if ((i10 & n.c.f61245m) == 0) {
                            i13 |= h0VarA0.t0(function25) ? 131072 : 65536;
                        }
                    }
                    i17 = i12 & 64;
                    if (i17 == 0) {
                        i13 |= 1572864;
                        function26 = function23;
                    } else {
                        function26 = function23;
                        if ((i10 & 1572864) == 0) {
                            i13 |= h0VarA0.t0(function26) ? 1048576 : 524288;
                        }
                    }
                    i18 = i12 & 128;
                    if (i18 == 0) {
                        i13 |= 12582912;
                        function27 = function24;
                    } else {
                        function27 = function24;
                        if ((i10 & 12582912) == 0) {
                            i13 |= h0VarA0.t0(function27) ? 8388608 : 4194304;
                        }
                    }
                    if ((i10 & 100663296) == 0) {
                        i13 |= ((i12 & 256) == 0 && h0VarA0.M(j5Var)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    if ((i10 & 805306368) == 0) {
                        i13 |= ((i12 & 512) == 0 && h0VarA0.M(vwVar)) ? 536870912 : 268435456;
                    }
                    if ((i11 & 6) != 0) {
                        i19 = i11 | (((i12 & 1024) == 0 && h0VarA0.M(wwVar)) ? 4 : 2);
                    } else {
                        i19 = i11;
                    }
                    if ((i11 & 48) == 0) {
                        i19 |= ((i12 & 2048) == 0 && h0VarA0.M(l1Var)) ? 32 : 16;
                    }
                    int i26 = i19;
                    i20 = i12 & 4096;
                    if (i20 == 0) {
                        i21 = i20;
                        i22 = i26 | androidx.media3.exoplayer.i5.R0;
                    } else {
                        int i27 = i26;
                        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                            i27 |= h0VarA0.M(jVar) ? 256 : 128;
                        }
                        i21 = i20;
                        i22 = i27;
                    }
                    if (h0VarA0.r((i13 & 306783379) == 306783378 || (i22 & org.objectweb.asm.w.H2) != 146, i13 & 1)) {
                        h0VarA0.E();
                        g0Var2 = g0Var;
                        z13 = z11;
                        wwVar2 = wwVar;
                        l1Var2 = l1Var;
                        jVar2 = jVar;
                        h0Var2 = h0VarA0;
                        function28 = function27;
                        j5Var2 = j5Var;
                        vwVar2 = vwVar;
                    } else {
                        h0VarA0.u0();
                        int i28 = i22;
                        androidx.compose.runtime.internal.g gVarE = null;
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            androidx.compose.ui.g0 g0Var5 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var;
                            boolean z16 = i15 != 0 ? true : z11;
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211 = i16 != 0 ? null : function25;
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212 = i17 != 0 ? null : function26;
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function213 = i18 != 0 ? null : function27;
                            if ((i12 & 256) != 0) {
                                i13 &= -234881025;
                                j5VarE = ti.f27612a.e(h0VarA0, 6);
                            } else {
                                j5VarE = j5Var;
                            }
                            if ((i12 & 512) != 0) {
                                i13 &= -1879048193;
                                vwVarG = ti.f27612a.g(h0VarA0, 6);
                            } else {
                                vwVarG = vwVar;
                            }
                            int i29 = i13;
                            if ((i12 & 1024) != 0) {
                                g0Var3 = g0Var5;
                                i23 = 6;
                                i24 = i21;
                                wwVarI = ti.f27612a.i(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, h0VarA0, 1572864, 63);
                                i25 = i28 & (-15);
                            } else {
                                g0Var3 = g0Var5;
                                i23 = 6;
                                i24 = i21;
                                wwVarI = wwVar;
                                i25 = i28;
                            }
                            if ((i12 & 2048) != 0) {
                                l1VarF = ti.f27612a.f(z16, z12, 0L, 0L, 0L, 0L, 0.0f, 0.0f, h0VarA0, ((i29 >> 12) & 14) | 100663296 | ((i29 << 3) & org.objectweb.asm.w.Y1), 252);
                                i25 &= -113;
                            } else {
                                l1VarF = l1Var;
                            }
                            if (i24 != 0) {
                                wwVar3 = wwVarI;
                                l1Var3 = l1VarF;
                                z14 = z16;
                                jVar3 = null;
                            } else {
                                jVar3 = jVar;
                                wwVar3 = wwVarI;
                                l1Var3 = l1VarF;
                                z14 = z16;
                            }
                            function29 = function211;
                            function26 = function212;
                            function210 = function213;
                            j5Var3 = j5VarE;
                            vwVar3 = vwVarG;
                            i13 = i29;
                            g0Var4 = g0Var3;
                        } else {
                            h0VarA0.E();
                            if ((i12 & 256) != 0) {
                                i13 &= -234881025;
                            }
                            if ((i12 & 512) != 0) {
                                i13 &= -1879048193;
                            }
                            int i30 = (i12 & 1024) != 0 ? i28 & (-15) : i28;
                            if ((i12 & 2048) != 0) {
                                i30 &= -113;
                            }
                            i25 = i30;
                            i23 = 6;
                            g0Var4 = g0Var;
                            z14 = z11;
                            j5Var3 = j5Var;
                            vwVar3 = vwVar;
                            wwVar3 = wwVar;
                            l1Var3 = l1Var;
                            jVar3 = jVar;
                            function29 = function25;
                            function210 = function27;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-1975409271, i13, i25, "androidx.compose.material3.InputChip (Chip.kt:645)");
                        }
                        if (function26 != null) {
                            h0VarA0.N(225175787);
                            z15 = true;
                            gVarE = androidx.compose.runtime.internal.a0.e(-570452295, true, new d(z14 ? 1.0f : c0.a1.f66632a.f(), dx.i(c0.a1.f66632a.a(), h0VarA0, i23), function26), h0VarA0, 54);
                            h0VarA0.J();
                        } else {
                            z15 = true;
                            h0VarA0.N(225773529);
                            h0VarA0.J();
                        }
                        androidx.compose.runtime.internal.g gVar = gVarE;
                        androidx.compose.ui.text.v4 v4VarE = ma0.e(c0.a1.f66632a.s(), h0VarA0, i23);
                        float fC = ti.f27612a.c();
                        boolean z17 = gVar != null ? z15 : false;
                        boolean z18 = function29 != null ? z15 : false;
                        if (function210 == null) {
                            z15 = false;
                        }
                        androidx.compose.foundation.layout.g8 g8VarE0 = e0(z17, z18, z15);
                        int i31 = i13 << 3;
                        int i32 = (i13 & 14) | ((i13 >> 6) & org.objectweb.asm.w.Y1) | (i31 & 896) | ((i13 >> 3) & 7168) | ((i13 << 6) & 57344) | (3670016 & i31) | (234881024 & i31) | (i31 & androidx.media3.common.z.J);
                        int i33 = ((i13 >> 27) & 14) | 3072;
                        int i34 = i25 << 3;
                        Q(z10, g0Var4, function02, z14, function2, v4VarE, function29, gVar, function210, j5Var3, vwVar3, wwVar3, l1Var3, fC, g8VarE0, jVar3, h0VarA0, i32, i33 | (i34 & org.objectweb.asm.w.Y1) | (i34 & 896) | ((i25 << 9) & org.objectweb.asm.w.f117652d));
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        h0Var2 = h0VarA0;
                        g0Var2 = g0Var4;
                        z13 = z14;
                        function25 = function29;
                        function28 = function210;
                        j5Var2 = j5Var3;
                        vwVar2 = vwVar3;
                        wwVar2 = wwVar3;
                        l1Var2 = l1Var3;
                        jVar2 = jVar3;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.r5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return x5.P(z10, function0, function2, g0Var2, z13, function25, function26, function28, j5Var2, vwVar2, wwVar2, l1Var2, jVar2, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i13 |= 24576;
                i16 = i12 & 32;
                if (i16 == 0) {
                }
                i17 = i12 & 64;
                if (i17 == 0) {
                }
                i18 = i12 & 128;
                if (i18 == 0) {
                }
                if ((i10 & 100663296) == 0) {
                }
                if ((i10 & 805306368) == 0) {
                }
                if ((i11 & 6) != 0) {
                }
                if ((i11 & 48) == 0) {
                }
                int i262 = i19;
                i20 = i12 & 4096;
                if (i20 == 0) {
                }
                if (h0VarA0.r((i13 & 306783379) == 306783378 || (i22 & org.objectweb.asm.w.H2) != 146, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            i15 = i12 & 16;
            if (i15 == 0) {
            }
            i16 = i12 & 32;
            if (i16 == 0) {
            }
            i17 = i12 & 64;
            if (i17 == 0) {
            }
            i18 = i12 & 128;
            if (i18 == 0) {
            }
            if ((i10 & 100663296) == 0) {
            }
            if ((i10 & 805306368) == 0) {
            }
            if ((i11 & 6) != 0) {
            }
            if ((i11 & 48) == 0) {
            }
            int i2622 = i19;
            i20 = i12 & 4096;
            if (i20 == 0) {
            }
            if (h0VarA0.r((i13 & 306783379) == 306783378 || (i22 & org.objectweb.asm.w.H2) != 146, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        i14 = i12 & 8;
        if (i14 == 0) {
        }
        i15 = i12 & 16;
        if (i15 == 0) {
        }
        i16 = i12 & 32;
        if (i16 == 0) {
        }
        i17 = i12 & 64;
        if (i17 == 0) {
        }
        i18 = i12 & 128;
        if (i18 == 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        if ((i10 & 805306368) == 0) {
        }
        if ((i11 & 6) != 0) {
        }
        if ((i11 & 48) == 0) {
        }
        int i26222 = i19;
        i20 = i12 & 4096;
        if (i20 == 0) {
        }
        if (h0VarA0.r((i13 & 306783379) == 306783378 || (i22 & org.objectweb.asm.w.H2) != 146, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P(boolean z10, Function0 function0, Function2 function2, androidx.compose.ui.g0 g0Var, boolean z11, Function2 function22, Function2 function23, Function2 function24, androidx.compose.ui.graphics.j5 j5Var, vw vwVar, ww wwVar, androidx.compose.foundation.l1 l1Var, androidx.compose.foundation.interaction.j jVar, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        O(z10, function0, function2, g0Var, z11, function22, function23, function24, j5Var, vwVar, wwVar, l1Var, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][_][_][_]]")
    @androidx.compose.runtime.q
    private static final void Q(final boolean z10, final androidx.compose.ui.g0 g0Var, final Function0<Unit> function0, final boolean z11, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final androidx.compose.ui.text.v4 v4Var, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, final androidx.compose.ui.graphics.j5 j5Var, final vw vwVar, final ww wwVar, final androidx.compose.foundation.l1 l1Var, final float f10, final androidx.compose.foundation.layout.g8 g8Var, final androidx.compose.foundation.interaction.j jVar, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        int i13;
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1786844928);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.M(g0Var) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.t0(function0) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= h0VarA0.P(z11) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= h0VarA0.t0(function2) ? 16384 : 8192;
        }
        if ((i10 & n.c.f61245m) == 0) {
            i12 |= h0VarA0.M(v4Var) ? 131072 : 65536;
        }
        if ((i10 & 1572864) == 0) {
            i12 |= h0VarA0.t0(function22) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i12 |= h0VarA0.t0(function23) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i12 |= h0VarA0.t0(function24) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if ((i10 & 805306368) == 0) {
            i12 |= h0VarA0.M(j5Var) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | (h0VarA0.M(vwVar) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= h0VarA0.M(wwVar) ? 32 : 16;
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
            i13 |= h0VarA0.M(l1Var) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= h0VarA0.R(f10) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i13 |= h0VarA0.M(g8Var) ? 16384 : 8192;
        }
        if ((i11 & n.c.f61245m) == 0) {
            i13 |= h0VarA0.M(jVar) ? 131072 : 65536;
        }
        int i14 = i13;
        if (h0VarA0.r(((i12 & 306783379) == 306783378 && (74899 & i14) == 74898) ? false : true, i12 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1786844928, i12, i14, "androidx.compose.material3.SelectableChip (Chip.kt:2003)");
            }
            if (jVar == null) {
                h0VarA0.N(73215547);
                Object objR0 = h0VarA0.r0();
                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = androidx.compose.foundation.interaction.i.a();
                    h0VarA0.h0(objR0);
                }
                h0VarA0.J();
                jVar2 = (androidx.compose.foundation.interaction.j) objR0;
            } else {
                h0VarA0.N(-828922852);
                h0VarA0.J();
                jVar2 = jVar;
            }
            Object objR02 = h0VarA0.r0();
            if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = new j5();
                h0VarA0.h0(objR02);
            }
            androidx.compose.runtime.d9<androidx.compose.ui.unit.i> d9VarL = null;
            int i15 = i12;
            androidx.compose.ui.g0 g0VarF = androidx.compose.ui.semantics.y.f(g0Var, false, (Function1) objR02, 1, null);
            long jA = vwVar.a(z11, z10);
            if (wwVar == null) {
                h0VarA0.N(73531126);
            } else {
                h0VarA0.N(-828912021);
                d9VarL = wwVar.l(z11, jVar2, h0VarA0, ((i15 >> 9) & 14) | ((i14 << 3) & 896));
            }
            h0VarA0.J();
            androidx.compose.foundation.interaction.j jVar3 = jVar2;
            h0Var2 = h0VarA0;
            t10.d(z10, function0, g0VarF, z11, j5Var, jA, 0L, 0.0f, d9VarL != null ? ((androidx.compose.ui.unit.i) ((androidx.compose.animation.core.p) d9VarL).getValue()).u() : 0, l1Var, jVar3, androidx.compose.runtime.internal.a0.e(-990050154, true, new e(vwVar, z11, z10, function2, v4Var, function22, function23, function24, f10, g8Var), h0Var2, 54), h0Var2, (i15 & 14) | ((i15 >> 3) & org.objectweb.asm.w.Y1) | (i15 & 7168) | ((i15 >> 15) & 57344) | ((i14 << 21) & androidx.media3.common.z.J), 48, 192);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.k5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return x5.S(z10, g0Var, function0, z11, function2, v4Var, function22, function23, function24, j5Var, vwVar, wwVar, l1Var, f10, g8Var, jVar, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R(androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.n.f35988b.getClass();
        androidx.compose.ui.semantics.h0.U1(k0Var, androidx.compose.ui.semantics.n.f35990d);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S(boolean z10, androidx.compose.ui.g0 g0Var, Function0 function0, boolean z11, Function2 function2, androidx.compose.ui.text.v4 v4Var, Function2 function22, Function2 function23, Function2 function24, androidx.compose.ui.graphics.j5 j5Var, vw vwVar, ww wwVar, androidx.compose.foundation.l1 l1Var, float f10, androidx.compose.foundation.layout.g8 g8Var, androidx.compose.foundation.interaction.j jVar, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        Q(z10, g0Var, function0, z11, function2, v4Var, function22, function23, function24, j5Var, vwVar, wwVar, l1Var, f10, g8Var, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11));
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x010a  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][_]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void T(@qd.l final Function0<Unit> function0, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m e5 e5Var, @qd.m f5 f5Var, @qd.m androidx.compose.foundation.l1 l1Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function0<Unit> function02;
        int i12;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        final androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z11;
        int i14;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        androidx.compose.ui.graphics.j5 j5Var2;
        e5 e5Var2;
        int i15;
        f5 f5VarL;
        int i16;
        int i17;
        androidx.compose.foundation.interaction.j jVar2;
        int i18;
        final boolean z12;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final e5 e5Var3;
        final f5 f5Var2;
        final androidx.compose.foundation.l1 l1Var2;
        final androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.runtime.o7 o7VarC0;
        int i19;
        androidx.compose.ui.graphics.j5 j5VarG;
        e5 e5VarJ;
        int i20;
        androidx.compose.ui.g0 g0Var3;
        int i21;
        boolean z13;
        androidx.compose.foundation.l1 l1VarI;
        int i22;
        androidx.compose.foundation.interaction.j jVar4;
        f5 f5Var3;
        androidx.compose.ui.graphics.j5 j5Var4;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        androidx.compose.foundation.l1 l1Var3;
        boolean z14;
        int i23;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-252243183);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(function02) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            function23 = function2;
        } else {
            function23 = function2;
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.t0(function23) ? 32 : 16;
            }
        }
        int i24 = i11 & 4;
        if (i24 != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 2048 : 1024;
                }
                i14 = i11 & 16;
                if (i14 != 0) {
                    i12 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        function24 = function22;
                        i12 |= h0VarA0.t0(function24) ? 16384 : 8192;
                    }
                    if ((196608 & i10) != 0) {
                        if ((i11 & 32) == 0) {
                            j5Var2 = j5Var;
                            int i25 = h0VarA0.M(j5Var2) ? 131072 : 65536;
                            i12 |= i25;
                        } else {
                            j5Var2 = j5Var;
                        }
                        i12 |= i25;
                    } else {
                        j5Var2 = j5Var;
                    }
                    if ((1572864 & i10) != 0) {
                        if ((i11 & 64) == 0) {
                            e5Var2 = e5Var;
                            int i26 = h0VarA0.M(e5Var2) ? 1048576 : 524288;
                            i12 |= i26;
                        } else {
                            e5Var2 = e5Var;
                        }
                        i12 |= i26;
                    } else {
                        e5Var2 = e5Var;
                    }
                    if ((i10 & 12582912) != 0) {
                        i15 = 12582912;
                        if ((i11 & 128) == 0) {
                            f5VarL = f5Var;
                            int i27 = h0VarA0.M(f5VarL) ? 8388608 : 4194304;
                            i12 |= i27;
                        } else {
                            f5VarL = f5Var;
                        }
                        i12 |= i27;
                    } else {
                        i15 = 12582912;
                        f5VarL = f5Var;
                    }
                    if ((i10 & 100663296) == 0) {
                        i12 |= ((i11 & 256) == 0 && h0VarA0.M(l1Var)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    i16 = i11 & 512;
                    if (i16 != 0) {
                        if ((i10 & 805306368) == 0) {
                            i17 = i16;
                            jVar2 = jVar;
                            i12 |= h0VarA0.M(jVar2) ? 536870912 : 268435456;
                        }
                        i18 = i12;
                        if (h0VarA0.r((i12 & 306783379) != 306783378, i18 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var4 = i24 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                boolean z15 = i13 == 0 ? z11 : true;
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27 = i14 != 0 ? null : function24;
                                if ((i11 & 32) != 0) {
                                    i19 = i18 & (-458753);
                                    j5VarG = q10.f26276a.g(h0VarA0, 6);
                                } else {
                                    i19 = i18;
                                    j5VarG = j5Var2;
                                }
                                if ((i11 & 64) != 0) {
                                    i19 &= -3670017;
                                    e5VarJ = q10.f26276a.j(h0VarA0, 6);
                                } else {
                                    e5VarJ = e5Var2;
                                }
                                int i28 = i19;
                                if ((i11 & 128) != 0) {
                                    i28 &= -29360129;
                                    i20 = 6;
                                    f5VarL = q10.f26276a.l(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, h0VarA0, 1572864, 63);
                                } else {
                                    i20 = 6;
                                }
                                if ((i11 & 256) != 0) {
                                    g0Var3 = g0Var4;
                                    i21 = i20;
                                    z13 = z15;
                                    l1VarI = q10.f26276a.i(z13, 0L, 0L, 0.0f, h0VarA0, ((i28 >> 9) & 14) | 24576, 14);
                                    i22 = i28 & (-234881025);
                                } else {
                                    g0Var3 = g0Var4;
                                    i21 = i20;
                                    z13 = z15;
                                    l1VarI = l1Var;
                                    i22 = i28;
                                }
                                if (i17 != 0) {
                                    f5Var3 = f5VarL;
                                    jVar4 = null;
                                } else {
                                    jVar4 = jVar;
                                    f5Var3 = f5VarL;
                                }
                                j5Var4 = j5VarG;
                                e5Var2 = e5VarJ;
                                function26 = function27;
                                l1Var3 = l1VarI;
                                z14 = z13;
                                i23 = i22;
                                g0Var2 = g0Var3;
                            } else {
                                h0VarA0.E();
                                if ((i11 & 32) != 0) {
                                    i18 &= -458753;
                                }
                                if ((i11 & 64) != 0) {
                                    i18 &= -3670017;
                                }
                                if ((i11 & 128) != 0) {
                                    i18 &= -29360129;
                                }
                                if ((i11 & 256) != 0) {
                                    i18 &= -234881025;
                                }
                                l1Var3 = l1Var;
                                i21 = 6;
                                jVar4 = jVar2;
                                function26 = function24;
                                j5Var4 = j5Var2;
                                f5Var3 = f5VarL;
                                i23 = i18;
                                z14 = z11;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-252243183, i23, -1, "androidx.compose.material3.SuggestionChip (Chip.kt:746)");
                            }
                            androidx.compose.ui.text.v4 v4VarE = ma0.e(c0.x2.f68280a.D(), h0VarA0, i21);
                            long jL = e5Var2.l(z14);
                            float fE = q10.f26276a.e();
                            androidx.compose.foundation.layout.g8 g8Var = f28752d;
                            int i29 = i23 << 6;
                            int i30 = ((i23 >> 6) & 14) | i15 | ((i23 << 3) & org.objectweb.asm.w.Y1) | ((i23 >> 3) & 896) | (i29 & 7168) | (i29 & 3670016);
                            int i31 = i23 << 9;
                            int i32 = i30 | (234881024 & i31) | (i31 & androidx.media3.common.z.J);
                            int i33 = i23 >> 21;
                            e5 e5Var4 = e5Var2;
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28 = function23;
                            androidx.compose.ui.g0 g0Var5 = g0Var2;
                            x(g0Var5, function02, z14, function28, v4VarE, jL, function26, null, j5Var4, e5Var4, f5Var3, l1Var3, fE, g8Var, jVar4, h0VarA0, i32, (i33 & org.objectweb.asm.w.Y1) | (i33 & 14) | 3456 | ((i23 >> 15) & 57344));
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            h0Var2 = h0VarA0;
                            g0Var2 = g0Var5;
                            z12 = z14;
                            function25 = function26;
                            j5Var3 = j5Var4;
                            e5Var3 = e5Var4;
                            f5Var2 = f5Var3;
                            l1Var2 = l1Var3;
                            jVar3 = jVar4;
                        } else {
                            h0VarA0.E();
                            z12 = z11;
                            function25 = function24;
                            h0Var2 = h0VarA0;
                            j5Var3 = j5Var2;
                            e5Var3 = e5Var2;
                            f5Var2 = f5VarL;
                            l1Var2 = l1Var;
                            jVar3 = jVar;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.q5
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return x5.W(function0, function2, g0Var2, z12, function25, j5Var3, e5Var3, f5Var2, l1Var2, jVar3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 805306368;
                    i17 = i16;
                    jVar2 = jVar;
                    i18 = i12;
                    if (h0VarA0.r((i12 & 306783379) != 306783378, i18 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function24 = function22;
                if ((196608 & i10) != 0) {
                }
                if ((1572864 & i10) != 0) {
                }
                if ((i10 & 12582912) != 0) {
                }
                if ((i10 & 100663296) == 0) {
                }
                i16 = i11 & 512;
                if (i16 != 0) {
                }
                i17 = i16;
                jVar2 = jVar;
                i18 = i12;
                if (h0VarA0.r((i12 & 306783379) != 306783378, i18 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z11 = z10;
            i14 = i11 & 16;
            if (i14 != 0) {
            }
            function24 = function22;
            if ((196608 & i10) != 0) {
            }
            if ((1572864 & i10) != 0) {
            }
            if ((i10 & 12582912) != 0) {
            }
            if ((i10 & 100663296) == 0) {
            }
            i16 = i11 & 512;
            if (i16 != 0) {
            }
            i17 = i16;
            jVar2 = jVar;
            i18 = i12;
            if (h0VarA0.r((i12 & 306783379) != 306783378, i18 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        z11 = z10;
        i14 = i11 & 16;
        if (i14 != 0) {
        }
        function24 = function22;
        if ((196608 & i10) != 0) {
        }
        if ((1572864 & i10) != 0) {
        }
        if ((i10 & 12582912) != 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        i16 = i11 & 512;
        if (i16 != 0) {
        }
        i17 = i16;
        jVar2 = jVar;
        i18 = i12;
        if (h0VarA0.r((i12 & 306783379) != 306783378, i18 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:186:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x010a  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with SuggestionChip that take a BorderStroke instead", replaceWith = @ReplaceWith(expression = "SuggestionChip(onClick, label, modifier, enabled, icon, shape, colors, elevation, border, interactionSource", imports = {}))
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][_]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void U(final Function0 function0, final Function2 function2, androidx.compose.ui.g0 g0Var, boolean z10, Function2 function22, androidx.compose.ui.graphics.j5 j5Var, e5 e5Var, f5 f5Var, d5 d5Var, androidx.compose.foundation.interaction.j jVar, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function0 function02;
        int i12;
        Function2 function23;
        final androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z11;
        int i14;
        Function2 function24;
        androidx.compose.ui.graphics.j5 j5Var2;
        e5 e5Var2;
        int i15;
        f5 f5VarL;
        int i16;
        int i17;
        androidx.compose.foundation.interaction.j jVar2;
        int i18;
        final boolean z12;
        androidx.compose.runtime.h0 h0Var2;
        final Function2 function25;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final e5 e5Var3;
        final f5 f5Var2;
        final d5 d5Var2;
        final androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.runtime.o7 o7VarC0;
        int i19;
        androidx.compose.ui.graphics.j5 j5VarG;
        e5 e5VarJ;
        int i20;
        androidx.compose.runtime.h0 h0Var3;
        d5 d5VarH;
        androidx.compose.foundation.interaction.j jVar4;
        androidx.compose.ui.graphics.j5 j5Var4;
        e5 e5Var4;
        int i21;
        f5 f5Var3;
        boolean z13;
        Function2 function26;
        androidx.compose.runtime.d9 d9VarA;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(270460261);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(function02) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            function23 = function2;
        } else {
            function23 = function2;
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.t0(function23) ? 32 : 16;
            }
        }
        int i22 = i11 & 4;
        if (i22 != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 2048 : 1024;
                }
                i14 = i11 & 16;
                if (i14 != 0) {
                    i12 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        function24 = function22;
                        i12 |= h0VarA0.t0(function24) ? 16384 : 8192;
                    }
                    if ((196608 & i10) != 0) {
                        if ((i11 & 32) == 0) {
                            j5Var2 = j5Var;
                            int i23 = h0VarA0.M(j5Var2) ? 131072 : 65536;
                            i12 |= i23;
                        } else {
                            j5Var2 = j5Var;
                        }
                        i12 |= i23;
                    } else {
                        j5Var2 = j5Var;
                    }
                    if ((1572864 & i10) != 0) {
                        if ((i11 & 64) == 0) {
                            e5Var2 = e5Var;
                            int i24 = h0VarA0.M(e5Var2) ? 1048576 : 524288;
                            i12 |= i24;
                        } else {
                            e5Var2 = e5Var;
                        }
                        i12 |= i24;
                    } else {
                        e5Var2 = e5Var;
                    }
                    if ((i10 & 12582912) != 0) {
                        i15 = 12582912;
                        if ((i11 & 128) == 0) {
                            f5VarL = f5Var;
                            int i25 = h0VarA0.M(f5VarL) ? 8388608 : 4194304;
                            i12 |= i25;
                        } else {
                            f5VarL = f5Var;
                        }
                        i12 |= i25;
                    } else {
                        i15 = 12582912;
                        f5VarL = f5Var;
                    }
                    if ((i10 & 100663296) == 0) {
                        i12 |= ((i11 & 256) == 0 && h0VarA0.M(d5Var)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    i16 = i11 & 512;
                    if (i16 != 0) {
                        if ((i10 & 805306368) == 0) {
                            i17 = i16;
                            jVar2 = jVar;
                            i12 |= h0VarA0.M(jVar2) ? 536870912 : 268435456;
                        }
                        i18 = i12;
                        if (h0VarA0.r((i12 & 306783379) != 306783378, i18 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var3 = i22 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                boolean z14 = i13 == 0 ? z11 : true;
                                Function2 function27 = i14 != 0 ? null : function24;
                                if ((i11 & 32) != 0) {
                                    i19 = i18 & (-458753);
                                    j5VarG = q10.f26276a.g(h0VarA0, 6);
                                } else {
                                    i19 = i18;
                                    j5VarG = j5Var2;
                                }
                                if ((i11 & 64) != 0) {
                                    i19 &= -3670017;
                                    e5VarJ = q10.f26276a.j(h0VarA0, 6);
                                } else {
                                    e5VarJ = e5Var2;
                                }
                                int i26 = i19;
                                if ((i11 & 128) != 0) {
                                    h0Var3 = h0VarA0;
                                    i26 &= -29360129;
                                    i20 = 6;
                                    f5VarL = q10.f26276a.l(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, h0Var3, 1572864, 63);
                                } else {
                                    i20 = 6;
                                    h0Var3 = h0VarA0;
                                }
                                if ((i11 & 256) != 0) {
                                    androidx.compose.runtime.h0 h0Var4 = h0Var3;
                                    d5VarH = q10.f26276a.h(0L, 0L, 0.0f, h0Var4, 3072, 7);
                                    h0Var3 = h0Var4;
                                    i26 &= -234881025;
                                } else {
                                    d5VarH = d5Var;
                                }
                                if (i17 != 0) {
                                    Object objR0 = h0Var3.r0();
                                    if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR0 = androidx.compose.foundation.interaction.i.a();
                                        h0Var3.h0(objR0);
                                    }
                                    g0Var2 = g0Var3;
                                    jVar4 = (androidx.compose.foundation.interaction.j) objR0;
                                } else {
                                    jVar4 = jVar;
                                    g0Var2 = g0Var3;
                                }
                                j5Var4 = j5VarG;
                                e5Var4 = e5VarJ;
                                i21 = i26;
                                f5Var3 = f5VarL;
                                z13 = z14;
                                function26 = function27;
                            } else {
                                h0VarA0.E();
                                if ((i11 & 32) != 0) {
                                    i18 &= -458753;
                                }
                                if ((i11 & 64) != 0) {
                                    i18 &= -3670017;
                                }
                                if ((i11 & 128) != 0) {
                                    i18 &= -29360129;
                                }
                                if ((i11 & 256) != 0) {
                                    i18 &= -234881025;
                                }
                                jVar4 = jVar2;
                                function26 = function24;
                                j5Var4 = j5Var2;
                                e5Var4 = e5Var2;
                                f5Var3 = f5VarL;
                                i21 = i18;
                                i20 = 6;
                                z13 = z11;
                                h0Var3 = h0VarA0;
                                d5VarH = d5Var;
                            }
                            h0Var3.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(270460261, i21, -1, "androidx.compose.material3.SuggestionChip (Chip.kt:828)");
                            }
                            androidx.compose.ui.text.v4 v4VarE = ma0.e(c0.x2.f68280a.D(), h0Var3, i20);
                            long jL = e5Var4.l(z13);
                            if (d5VarH == null) {
                                h0Var3.N(-75666041);
                                h0Var3.J();
                                d9VarA = null;
                            } else {
                                h0Var3.N(-2080650822);
                                d9VarA = d5VarH.a(z13, h0Var3, ((i21 >> 9) & 14) | ((i21 >> 21) & org.objectweb.asm.w.Y1));
                                h0Var3.J();
                            }
                            androidx.compose.foundation.l1 l1Var = d9VarA != null ? (androidx.compose.foundation.l1) d9VarA.getValue() : null;
                            float fE = q10.f26276a.e();
                            androidx.compose.foundation.layout.g8 g8Var = f28752d;
                            int i27 = i21 << 6;
                            int i28 = ((i21 >> 6) & 14) | i15 | ((i21 << 3) & org.objectweb.asm.w.Y1) | ((i21 >> 3) & 896) | (i27 & 7168) | (i27 & 3670016);
                            int i29 = i21 << 9;
                            e5 e5Var5 = e5Var4;
                            androidx.compose.runtime.h0 h0Var5 = h0Var3;
                            Function2 function28 = function23;
                            androidx.compose.ui.g0 g0Var4 = g0Var2;
                            x(g0Var4, function02, z13, function28, v4VarE, jL, function26, null, j5Var4, e5Var5, f5Var3, l1Var, fE, g8Var, jVar4, h0Var5, i28 | (234881024 & i29) | (i29 & androidx.media3.common.z.J), ((i21 >> 21) & 14) | 3456 | ((i21 >> 15) & 57344));
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            d5Var2 = d5VarH;
                            h0Var2 = h0Var5;
                            g0Var2 = g0Var4;
                            z12 = z13;
                            function25 = function26;
                            j5Var3 = j5Var4;
                            e5Var3 = e5Var5;
                            f5Var2 = f5Var3;
                            jVar3 = jVar4;
                        } else {
                            h0VarA0.E();
                            z12 = z11;
                            h0Var2 = h0VarA0;
                            function25 = function24;
                            j5Var3 = j5Var2;
                            e5Var3 = e5Var2;
                            f5Var2 = f5VarL;
                            d5Var2 = d5Var;
                            jVar3 = jVar;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.w5
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return x5.V(function0, function2, g0Var2, z12, function25, j5Var3, e5Var3, f5Var2, d5Var2, jVar3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 805306368;
                    i17 = i16;
                    jVar2 = jVar;
                    i18 = i12;
                    if (h0VarA0.r((i12 & 306783379) != 306783378, i18 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function24 = function22;
                if ((196608 & i10) != 0) {
                }
                if ((1572864 & i10) != 0) {
                }
                if ((i10 & 12582912) != 0) {
                }
                if ((i10 & 100663296) == 0) {
                }
                i16 = i11 & 512;
                if (i16 != 0) {
                }
                i17 = i16;
                jVar2 = jVar;
                i18 = i12;
                if (h0VarA0.r((i12 & 306783379) != 306783378, i18 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z11 = z10;
            i14 = i11 & 16;
            if (i14 != 0) {
            }
            function24 = function22;
            if ((196608 & i10) != 0) {
            }
            if ((1572864 & i10) != 0) {
            }
            if ((i10 & 12582912) != 0) {
            }
            if ((i10 & 100663296) == 0) {
            }
            i16 = i11 & 512;
            if (i16 != 0) {
            }
            i17 = i16;
            jVar2 = jVar;
            i18 = i12;
            if (h0VarA0.r((i12 & 306783379) != 306783378, i18 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        z11 = z10;
        i14 = i11 & 16;
        if (i14 != 0) {
        }
        function24 = function22;
        if ((196608 & i10) != 0) {
        }
        if ((1572864 & i10) != 0) {
        }
        if ((i10 & 12582912) != 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        i16 = i11 & 512;
        if (i16 != 0) {
        }
        i17 = i16;
        jVar2 = jVar;
        i18 = i12;
        if (h0VarA0.r((i12 & 306783379) != 306783378, i18 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V(Function0 function0, Function2 function2, androidx.compose.ui.g0 g0Var, boolean z10, Function2 function22, androidx.compose.ui.graphics.j5 j5Var, e5 e5Var, f5 f5Var, d5 d5Var, androidx.compose.foundation.interaction.j jVar, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        U(function0, function2, g0Var, z10, function22, j5Var, e5Var, f5Var, d5Var, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W(Function0 function0, Function2 function2, androidx.compose.ui.g0 g0Var, boolean z10, Function2 function22, androidx.compose.ui.graphics.j5 j5Var, e5 e5Var, f5 f5Var, androidx.compose.foundation.l1 l1Var, androidx.compose.foundation.interaction.j jVar, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        T(function0, function2, g0Var, z10, function22, j5Var, e5Var, f5Var, l1Var, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @qd.l
    public static final e5 d0(@qd.l o6 o6Var) {
        e5 e5VarU = o6Var.U();
        if (e5VarU != null) {
            return e5VarU;
        }
        h2.a aVar = androidx.compose.ui.graphics.h2.f32494b;
        aVar.getClass();
        long j10 = androidx.compose.ui.graphics.h2.f32506n;
        c0.x2 x2Var = c0.x2.f68280a;
        long jO = r6.o(o6Var, x2Var.C());
        long jO2 = r6.o(o6Var, x2Var.E());
        aVar.getClass();
        long j11 = androidx.compose.ui.graphics.h2.f32507o;
        aVar.getClass();
        long j12 = androidx.compose.ui.graphics.h2.f32506n;
        long jW = androidx.compose.ui.graphics.h2.w(r6.o(o6Var, x2Var.c()), x2Var.d(), 0.0f, 0.0f, 0.0f, 14, null);
        long jW2 = androidx.compose.ui.graphics.h2.w(r6.o(o6Var, x2Var.e()), x2Var.f(), 0.0f, 0.0f, 0.0f, 14, null);
        aVar.getClass();
        e5 e5Var = new e5(j10, jO, jO2, j11, j12, jW, jW2, androidx.compose.ui.graphics.h2.f32507o, null);
        o6Var.L1(e5Var);
        return e5Var;
    }

    private static final androidx.compose.foundation.layout.g8 e0(boolean z10, boolean z11, boolean z12) {
        return androidx.compose.foundation.layout.d8.j((z10 || !z11) ? 4 : 8, 0.0f, z12 ? 8 : 4, 0.0f, 10, null);
    }

    static /* synthetic */ androidx.compose.foundation.layout.g8 f0(boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        if ((i10 & 4) != 0) {
            z12 = false;
        }
        return e0(z10, z11, z12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @androidx.compose.runtime.q
    public static final Function2<androidx.compose.runtime.h0, Integer, Unit> g0(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, long j10, androidx.compose.runtime.h0 h0Var, int i10) {
        Function2 function23;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1330309098, i10, -1, "androidx.compose.material3.leadingContent (Chip.kt:2212)");
        }
        if (function2 != null) {
            h0Var.N(-1473203984);
            h0Var.J();
            function23 = function2;
        } else if (function22 != null) {
            h0Var.N(1575390813);
            Function2 function2E = androidx.compose.runtime.internal.a0.e(-237350650, true, new f(j10, function22), h0Var, 54);
            h0Var.J();
            function23 = function2E;
        } else {
            h0Var.N(1575618259);
            h0Var.J();
            function23 = null;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return function23;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.q
    public static final <T> androidx.compose.runtime.d9<T> h0(T t10, androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-618198444, i10, -1, "androidx.compose.material3.rememberRetainedState (Chip.kt:2248)");
        }
        Object objR0 = h0Var.r0();
        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = androidx.compose.runtime.y8.g(t10, null, 2, null);
            h0Var.h0(objR0);
        }
        androidx.compose.runtime.e5 e5Var = (androidx.compose.runtime.e5) objR0;
        if (t10 != null) {
            e5Var.setValue(t10);
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return e5Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.q
    public static final Function2<androidx.compose.runtime.h0, Integer, Unit> i0(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, long j10, androidx.compose.runtime.h0 h0Var, int i10) {
        androidx.compose.runtime.internal.g gVarE;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-165980551, i10, -1, "androidx.compose.material3.trailingContent (Chip.kt:2231)");
        }
        if (function2 != null) {
            h0Var.N(-1219055576);
            gVarE = androidx.compose.runtime.internal.a0.e(-566924201, true, new g(j10, function2), h0Var, 54);
            h0Var.J();
        } else {
            h0Var.N(-1218863531);
            h0Var.J();
            gVarE = null;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return gVarE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][_][_][_]]")
    @androidx.compose.runtime.q
    public static final void r(final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final androidx.compose.ui.text.v4 v4Var, final long j10, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, final long j11, final long j12, final float f10, final androidx.compose.foundation.layout.g8 g8Var, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        long j13;
        long j14;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-2070754602);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.M(v4Var) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.U(j10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            function25 = function22;
            i11 |= h0VarA0.t0(function25) ? 2048 : 1024;
        } else {
            function25 = function22;
        }
        if ((i10 & 24576) == 0) {
            function26 = function23;
            i11 |= h0VarA0.t0(function26) ? 16384 : 8192;
        } else {
            function26 = function23;
        }
        if ((196608 & i10) == 0) {
            function27 = function24;
            i11 |= h0VarA0.t0(function27) ? 131072 : 65536;
        } else {
            function27 = function24;
        }
        if ((1572864 & i10) == 0) {
            j13 = j11;
            i11 |= h0VarA0.U(j13) ? 1048576 : 524288;
        } else {
            j13 = j11;
        }
        if ((12582912 & i10) == 0) {
            j14 = j12;
            i11 |= h0VarA0.U(j14) ? 8388608 : 4194304;
        } else {
            j14 = j12;
        }
        if ((100663296 & i10) == 0) {
            i11 |= h0VarA0.R(f10) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if ((i10 & 805306368) == 0) {
            i11 |= h0VarA0.M(g8Var) ? 536870912 : 268435456;
        }
        if (h0VarA0.r((i11 & 306783379) != 306783378, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-2070754602, i11, -1, "androidx.compose.material3.AnimatingChipContent (Chip.kt:2114)");
            }
            androidx.compose.runtime.y0.g(new androidx.compose.runtime.h6[]{f7.a().e(androidx.compose.ui.graphics.h2.n(j10)), q50.I().e(v4Var)}, androidx.compose.runtime.internal.a0.e(-668234218, true, new a(f10, g8Var, function26, function25, function27, j13, function2, j14), h0VarA0, 54), h0VarA0, androidx.compose.runtime.h6.f30453i | 48);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.u5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return x5.s(function2, v4Var, j10, function22, function23, function24, j11, j12, f10, g8Var, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(Function2 function2, androidx.compose.ui.text.v4 v4Var, long j10, Function2 function22, Function2 function23, Function2 function24, long j11, long j12, float f10, androidx.compose.foundation.layout.g8 g8Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        r(function2, v4Var, j10, function22, function23, function24, j11, j12, f10, g8Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:192:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0108  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][_][_]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void t(@qd.l final Function0<Unit> function0, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m e5 e5Var, @qd.m f5 f5Var, @qd.m androidx.compose.foundation.l1 l1Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        boolean z11;
        int i15;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        int i16;
        e5 e5VarC;
        int i17;
        int i18;
        int i19;
        int i20;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        final f5 f5Var2;
        final androidx.compose.foundation.interaction.j jVar2;
        final boolean z12;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final e5 e5Var2;
        final androidx.compose.ui.g0 g0Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        final androidx.compose.foundation.l1 l1Var2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.graphics.j5 j5VarM;
        int i21;
        androidx.compose.ui.g0 g0Var4;
        int i22;
        int i23;
        f5 f5VarE;
        boolean z13;
        androidx.compose.foundation.l1 l1VarB;
        int i24;
        androidx.compose.ui.graphics.j5 j5Var3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.foundation.l1 l1Var3;
        int i25;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        f5 f5Var3;
        androidx.compose.ui.g0 g0Var5;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1192083339);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (h0VarA0.t0(function0) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
            function24 = function2;
        } else {
            function24 = function2;
            if ((i10 & 48) == 0) {
                i13 |= h0VarA0.t0(function24) ? 32 : 16;
            }
        }
        int i26 = i12 & 4;
        if (i26 != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i14 = i12 & 8;
            if (i14 == 0) {
                i13 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z11 = z10;
                    i13 |= h0VarA0.P(z11) ? 2048 : 1024;
                }
                i15 = i12 & 16;
                if (i15 == 0) {
                    if ((i10 & 24576) == 0) {
                        function25 = function22;
                        i13 |= h0VarA0.t0(function25) ? 16384 : 8192;
                    }
                    i16 = i12 & 32;
                    if (i16 == 0) {
                        i13 |= n.c.f61245m;
                    } else if ((i10 & n.c.f61245m) == 0) {
                        i13 |= h0VarA0.t0(function23) ? 131072 : 65536;
                    }
                    if ((i10 & 1572864) == 0) {
                        i13 |= ((i12 & 64) == 0 && h0VarA0.M(j5Var)) ? 1048576 : 524288;
                    }
                    if ((i10 & 12582912) != 0) {
                        if ((i12 & 128) == 0) {
                            e5VarC = e5Var;
                            int i27 = h0VarA0.M(e5VarC) ? 8388608 : 4194304;
                            i13 |= i27;
                        } else {
                            e5VarC = e5Var;
                        }
                        i13 |= i27;
                    } else {
                        e5VarC = e5Var;
                    }
                    if ((i10 & 100663296) == 0) {
                        i13 |= ((i12 & 256) == 0 && h0VarA0.M(f5Var)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    if ((i10 & 805306368) == 0) {
                        i13 |= ((i12 & 512) == 0 && h0VarA0.M(l1Var)) ? 536870912 : 268435456;
                    }
                    i17 = i12 & 1024;
                    if (i17 == 0) {
                        i18 = i17;
                        i19 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        i18 = i17;
                        i19 = i11 | (h0VarA0.M(jVar) ? 4 : 2);
                    } else {
                        i18 = i17;
                        i19 = i11;
                    }
                    i20 = i13;
                    if (h0VarA0.r((i13 & 306783379) == 306783378 || (i19 & 3) != 2, i20 & 1)) {
                        h0VarA0.E();
                        function26 = function23;
                        f5Var2 = f5Var;
                        jVar2 = jVar;
                        z12 = z11;
                        h0Var2 = h0VarA0;
                        j5Var2 = j5Var;
                        e5Var2 = e5VarC;
                        g0Var3 = g0Var2;
                        function27 = function25;
                        l1Var2 = l1Var;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            androidx.compose.ui.g0 g0Var6 = i26 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            boolean z14 = i14 == 0 ? z11 : true;
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210 = i15 != 0 ? null : function25;
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211 = i16 != 0 ? null : function23;
                            if ((i12 & 64) != 0) {
                                i21 = i20 & (-3670017);
                                j5VarM = d2.f21314a.m(h0VarA0, 6);
                            } else {
                                j5VarM = j5Var;
                                i21 = i20;
                            }
                            if ((i12 & 128) != 0) {
                                e5VarC = d2.f21314a.c(h0VarA0, 6);
                                i21 &= -29360129;
                            }
                            e5 e5Var3 = e5VarC;
                            int i28 = i21;
                            if ((i12 & 256) != 0) {
                                g0Var4 = g0Var6;
                                i23 = i19;
                                i22 = 6;
                                i28 &= -234881025;
                                f5VarE = d2.f21314a.e(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, h0VarA0, 1572864, 63);
                            } else {
                                g0Var4 = g0Var6;
                                i22 = 6;
                                i23 = i19;
                                f5VarE = f5Var;
                            }
                            if ((i12 & 512) != 0) {
                                z13 = z14;
                                l1VarB = d2.f21314a.b(z13, 0L, 0L, 0.0f, h0VarA0, ((i28 >> 9) & 14) | 24576, 14);
                                i24 = i28 & (-1879048193);
                            } else {
                                z13 = z14;
                                l1VarB = l1Var;
                                i24 = i28;
                            }
                            if (i18 != 0) {
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212 = function210;
                                j5Var3 = j5VarM;
                                function28 = function212;
                                l1Var3 = l1VarB;
                                i25 = i24;
                                f5Var3 = f5VarE;
                                e5VarC = e5Var3;
                                jVar3 = null;
                                function29 = function211;
                            } else {
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function213 = function210;
                                j5Var3 = j5VarM;
                                function28 = function213;
                                jVar3 = jVar;
                                l1Var3 = l1VarB;
                                i25 = i24;
                                function29 = function211;
                                f5Var3 = f5VarE;
                                e5VarC = e5Var3;
                            }
                            g0Var5 = g0Var4;
                        } else {
                            h0VarA0.E();
                            int i29 = (i12 & 64) != 0 ? i20 & (-3670017) : i20;
                            if ((i12 & 128) != 0) {
                                i29 &= -29360129;
                            }
                            if ((i12 & 256) != 0) {
                                i29 &= -234881025;
                            }
                            if ((i12 & 512) != 0) {
                                i29 &= -1879048193;
                            }
                            function29 = function23;
                            j5Var3 = j5Var;
                            f5Var3 = f5Var;
                            l1Var3 = l1Var;
                            jVar3 = jVar;
                            i22 = 6;
                            g0Var5 = g0Var2;
                            function28 = function25;
                            i25 = i29;
                            i23 = i19;
                            z13 = z11;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(1192083339, i25, i23, "androidx.compose.material3.AssistChip (Chip.kt:146)");
                        }
                        androidx.compose.ui.text.v4 v4VarE = ma0.e(c0.g.f67105a.F(), h0VarA0, i22);
                        long jL = e5VarC.l(z13);
                        float fK = d2.f21314a.k();
                        androidx.compose.foundation.layout.g8 g8Var = f28750b;
                        int i30 = i25 << 6;
                        int i31 = ((i25 >> 6) & 14) | ((i25 << 3) & org.objectweb.asm.w.Y1) | ((i25 >> 3) & 896) | (i30 & 7168) | (3670016 & i30) | (29360128 & i30) | (234881024 & i30) | (i30 & androidx.media3.common.z.J);
                        int i32 = i25 >> 24;
                        boolean z15 = z13;
                        e5 e5Var4 = e5VarC;
                        x(g0Var5, function0, z15, function24, v4VarE, jL, function28, function29, j5Var3, e5Var4, f5Var3, l1Var3, fK, g8Var, jVar3, h0VarA0, i31, (i32 & org.objectweb.asm.w.Y1) | (i32 & 14) | 3456 | ((i23 << 12) & 57344));
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        h0Var2 = h0VarA0;
                        g0Var3 = g0Var5;
                        z12 = z15;
                        function27 = function28;
                        function26 = function29;
                        j5Var2 = j5Var3;
                        e5Var2 = e5Var4;
                        f5Var2 = f5Var3;
                        l1Var2 = l1Var3;
                        jVar2 = jVar3;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.m5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return x5.v(function0, function2, g0Var3, z12, function27, function26, j5Var2, e5Var2, f5Var2, l1Var2, jVar2, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i13 |= 24576;
                function25 = function22;
                i16 = i12 & 32;
                if (i16 == 0) {
                }
                if ((i10 & 1572864) == 0) {
                }
                if ((i10 & 12582912) != 0) {
                }
                if ((i10 & 100663296) == 0) {
                }
                if ((i10 & 805306368) == 0) {
                }
                i17 = i12 & 1024;
                if (i17 == 0) {
                }
                i20 = i13;
                if (h0VarA0.r((i13 & 306783379) == 306783378 || (i19 & 3) != 2, i20 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z11 = z10;
            i15 = i12 & 16;
            if (i15 == 0) {
            }
            function25 = function22;
            i16 = i12 & 32;
            if (i16 == 0) {
            }
            if ((i10 & 1572864) == 0) {
            }
            if ((i10 & 12582912) != 0) {
            }
            if ((i10 & 100663296) == 0) {
            }
            if ((i10 & 805306368) == 0) {
            }
            i17 = i12 & 1024;
            if (i17 == 0) {
            }
            i20 = i13;
            if (h0VarA0.r((i13 & 306783379) == 306783378 || (i19 & 3) != 2, i20 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i14 = i12 & 8;
        if (i14 == 0) {
        }
        z11 = z10;
        i15 = i12 & 16;
        if (i15 == 0) {
        }
        function25 = function22;
        i16 = i12 & 32;
        if (i16 == 0) {
        }
        if ((i10 & 1572864) == 0) {
        }
        if ((i10 & 12582912) != 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        if ((i10 & 805306368) == 0) {
        }
        i17 = i12 & 1024;
        if (i17 == 0) {
        }
        i20 = i13;
        if (h0VarA0.r((i13 & 306783379) == 306783378 || (i19 & 3) != 2, i20 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:200:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0108  */
    /* JADX WARN: Type inference failed for: r6v17, types: [androidx.compose.runtime.d9] */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with AssistChip that take a BorderStroke instead", replaceWith = @ReplaceWith(expression = "AssistChip(onClick, label, modifier, enabled,leadingIcon, trailingIcon, shape, colors, elevation, border, interactionSource", imports = {}))
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][_][_]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void u(final Function0 function0, final Function2 function2, androidx.compose.ui.g0 g0Var, boolean z10, Function2 function22, Function2 function23, androidx.compose.ui.graphics.j5 j5Var, e5 e5Var, f5 f5Var, d5 d5Var, androidx.compose.foundation.interaction.j jVar, androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        Function2 function24;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        boolean z11;
        int i15;
        Function2 function25;
        int i16;
        e5 e5VarC;
        int i17;
        int i18;
        int i19;
        int i20;
        final Function2 function26;
        final f5 f5Var2;
        final androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.h0 h0Var2;
        final boolean z12;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final e5 e5Var2;
        final androidx.compose.ui.g0 g0Var3;
        final Function2 function27;
        final d5 d5Var2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.graphics.j5 j5VarM;
        int i21;
        androidx.compose.ui.g0 g0Var4;
        int i22;
        int i23;
        androidx.compose.runtime.h0 h0Var3;
        f5 f5VarE;
        d5 d5VarA;
        int i24;
        androidx.compose.ui.graphics.j5 j5Var3;
        Function2 function28;
        androidx.compose.foundation.interaction.j jVar3;
        int i25;
        f5 f5Var3;
        androidx.compose.foundation.l1 l1Var;
        d5 d5Var3;
        Function2 function29;
        boolean z13;
        androidx.compose.ui.g0 g0Var5;
        ?? r62;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1930061919);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (h0VarA0.t0(function0) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
            function24 = function2;
        } else {
            function24 = function2;
            if ((i10 & 48) == 0) {
                i13 |= h0VarA0.t0(function24) ? 32 : 16;
            }
        }
        int i26 = i12 & 4;
        if (i26 != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i14 = i12 & 8;
            if (i14 == 0) {
                i13 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z11 = z10;
                    i13 |= h0VarA0.P(z11) ? 2048 : 1024;
                }
                i15 = i12 & 16;
                if (i15 == 0) {
                    if ((i10 & 24576) == 0) {
                        function25 = function22;
                        i13 |= h0VarA0.t0(function25) ? 16384 : 8192;
                    }
                    i16 = i12 & 32;
                    if (i16 == 0) {
                        i13 |= n.c.f61245m;
                    } else if ((i10 & n.c.f61245m) == 0) {
                        i13 |= h0VarA0.t0(function23) ? 131072 : 65536;
                    }
                    if ((i10 & 1572864) == 0) {
                        i13 |= ((i12 & 64) == 0 && h0VarA0.M(j5Var)) ? 1048576 : 524288;
                    }
                    if ((i10 & 12582912) != 0) {
                        if ((i12 & 128) == 0) {
                            e5VarC = e5Var;
                            int i27 = h0VarA0.M(e5VarC) ? 8388608 : 4194304;
                            i13 |= i27;
                        } else {
                            e5VarC = e5Var;
                        }
                        i13 |= i27;
                    } else {
                        e5VarC = e5Var;
                    }
                    if ((i10 & 100663296) == 0) {
                        i13 |= ((i12 & 256) == 0 && h0VarA0.M(f5Var)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    if ((i10 & 805306368) == 0) {
                        i13 |= ((i12 & 512) == 0 && h0VarA0.M(d5Var)) ? 536870912 : 268435456;
                    }
                    i17 = i12 & 1024;
                    if (i17 == 0) {
                        i18 = i17;
                        i19 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        i18 = i17;
                        i19 = i11 | (h0VarA0.M(jVar) ? 4 : 2);
                    } else {
                        i18 = i17;
                        i19 = i11;
                    }
                    i20 = i13;
                    if (h0VarA0.r((i13 & 306783379) == 306783378 || (i19 & 3) != 2, i20 & 1)) {
                        h0VarA0.E();
                        function26 = function23;
                        f5Var2 = f5Var;
                        jVar2 = jVar;
                        h0Var2 = h0VarA0;
                        z12 = z11;
                        j5Var2 = j5Var;
                        e5Var2 = e5VarC;
                        g0Var3 = g0Var2;
                        function27 = function25;
                        d5Var2 = d5Var;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            androidx.compose.ui.g0 g0Var6 = i26 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            boolean z14 = i14 == 0 ? z11 : true;
                            Function2 function210 = i15 != 0 ? null : function25;
                            Function2 function211 = i16 != 0 ? null : function23;
                            if ((i12 & 64) != 0) {
                                i21 = i20 & (-3670017);
                                j5VarM = d2.f21314a.m(h0VarA0, 6);
                            } else {
                                j5VarM = j5Var;
                                i21 = i20;
                            }
                            if ((i12 & 128) != 0) {
                                e5VarC = d2.f21314a.c(h0VarA0, 6);
                                i21 &= -29360129;
                            }
                            e5 e5Var3 = e5VarC;
                            int i28 = i21;
                            if ((i12 & 256) != 0) {
                                h0Var3 = h0VarA0;
                                g0Var4 = g0Var6;
                                i23 = i19;
                                i22 = 6;
                                i28 &= -234881025;
                                f5VarE = d2.f21314a.e(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, h0Var3, 1572864, 63);
                            } else {
                                g0Var4 = g0Var6;
                                i22 = 6;
                                i23 = i19;
                                h0Var3 = h0VarA0;
                                f5VarE = f5Var;
                            }
                            if ((i12 & 512) != 0) {
                                androidx.compose.runtime.h0 h0Var4 = h0Var3;
                                d5VarA = d2.f21314a.a(0L, 0L, 0.0f, h0Var4, 3072, 7);
                                h0Var3 = h0Var4;
                                i24 = i28 & (-1879048193);
                            } else {
                                d5VarA = d5Var;
                                i24 = i28;
                            }
                            if (i18 != 0) {
                                Object objR0 = h0Var3.r0();
                                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR0 = androidx.compose.foundation.interaction.i.a();
                                    h0Var3.h0(objR0);
                                }
                                Function2 function212 = function210;
                                j5Var3 = j5VarM;
                                function28 = function212;
                                i25 = i24;
                                jVar3 = (androidx.compose.foundation.interaction.j) objR0;
                            } else {
                                Function2 function213 = function210;
                                j5Var3 = j5VarM;
                                function28 = function213;
                                jVar3 = jVar;
                                i25 = i24;
                            }
                            f5Var3 = f5VarE;
                            e5VarC = e5Var3;
                            l1Var = null;
                            d5Var3 = d5VarA;
                            function29 = function211;
                            z13 = z14;
                            g0Var5 = g0Var4;
                        } else {
                            h0VarA0.E();
                            int i29 = (i12 & 64) != 0 ? i20 & (-3670017) : i20;
                            if ((i12 & 128) != 0) {
                                i29 &= -29360129;
                            }
                            if ((i12 & 256) != 0) {
                                i29 &= -234881025;
                            }
                            if ((i12 & 512) != 0) {
                                i29 &= -1879048193;
                            }
                            j5Var3 = j5Var;
                            f5Var3 = f5Var;
                            jVar3 = jVar;
                            i25 = i29;
                            i22 = 6;
                            i23 = i19;
                            g0Var5 = g0Var2;
                            z13 = z11;
                            function28 = function25;
                            l1Var = null;
                            function29 = function23;
                            d5Var3 = d5Var;
                            h0Var3 = h0VarA0;
                        }
                        h0Var3.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(1930061919, i25, i23, "androidx.compose.material3.AssistChip (Chip.kt:231)");
                        }
                        androidx.compose.ui.text.v4 v4VarE = ma0.e(c0.g.f67105a.F(), h0Var3, i22);
                        long jL = e5VarC.l(z13);
                        if (d5Var3 == null) {
                            h0Var3.N(1748832781);
                            h0Var3.J();
                            r62 = l1Var;
                        } else {
                            h0Var3.N(-636322700);
                            androidx.compose.runtime.d9 d9VarA = d5Var3.a(z13, h0Var3, ((i25 >> 9) & 14) | ((i25 >> 24) & org.objectweb.asm.w.Y1));
                            h0Var3.J();
                            r62 = d9VarA;
                        }
                        if (r62 != 0) {
                            l1Var = (androidx.compose.foundation.l1) r62.getValue();
                        }
                        int i30 = i25 << 6;
                        boolean z15 = z13;
                        e5 e5Var4 = e5VarC;
                        androidx.compose.runtime.h0 h0Var5 = h0Var3;
                        x(g0Var5, function0, z15, function24, v4VarE, jL, function28, function29, j5Var3, e5Var4, f5Var3, l1Var, d2.f21314a.k(), f28750b, jVar3, h0Var5, ((i25 >> 6) & 14) | ((i25 << 3) & org.objectweb.asm.w.Y1) | ((i25 >> 3) & 896) | (i30 & 7168) | (3670016 & i30) | (29360128 & i30) | (234881024 & i30) | (i30 & androidx.media3.common.z.J), ((i25 >> 24) & 14) | 3456 | ((i23 << 12) & 57344));
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        d5Var2 = d5Var3;
                        h0Var2 = h0Var5;
                        g0Var3 = g0Var5;
                        z12 = z15;
                        function27 = function28;
                        function26 = function29;
                        j5Var2 = j5Var3;
                        e5Var2 = e5Var4;
                        f5Var2 = f5Var3;
                        jVar2 = jVar3;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.t5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return x5.w(function0, function2, g0Var3, z12, function27, function26, j5Var2, e5Var2, f5Var2, d5Var2, jVar2, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i13 |= 24576;
                function25 = function22;
                i16 = i12 & 32;
                if (i16 == 0) {
                }
                if ((i10 & 1572864) == 0) {
                }
                if ((i10 & 12582912) != 0) {
                }
                if ((i10 & 100663296) == 0) {
                }
                if ((i10 & 805306368) == 0) {
                }
                i17 = i12 & 1024;
                if (i17 == 0) {
                }
                i20 = i13;
                if (h0VarA0.r((i13 & 306783379) == 306783378 || (i19 & 3) != 2, i20 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z11 = z10;
            i15 = i12 & 16;
            if (i15 == 0) {
            }
            function25 = function22;
            i16 = i12 & 32;
            if (i16 == 0) {
            }
            if ((i10 & 1572864) == 0) {
            }
            if ((i10 & 12582912) != 0) {
            }
            if ((i10 & 100663296) == 0) {
            }
            if ((i10 & 805306368) == 0) {
            }
            i17 = i12 & 1024;
            if (i17 == 0) {
            }
            i20 = i13;
            if (h0VarA0.r((i13 & 306783379) == 306783378 || (i19 & 3) != 2, i20 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i14 = i12 & 8;
        if (i14 == 0) {
        }
        z11 = z10;
        i15 = i12 & 16;
        if (i15 == 0) {
        }
        function25 = function22;
        i16 = i12 & 32;
        if (i16 == 0) {
        }
        if ((i10 & 1572864) == 0) {
        }
        if ((i10 & 12582912) != 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        if ((i10 & 805306368) == 0) {
        }
        i17 = i12 & 1024;
        if (i17 == 0) {
        }
        i20 = i13;
        if (h0VarA0.r((i13 & 306783379) == 306783378 || (i19 & 3) != 2, i20 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(Function0 function0, Function2 function2, androidx.compose.ui.g0 g0Var, boolean z10, Function2 function22, Function2 function23, androidx.compose.ui.graphics.j5 j5Var, e5 e5Var, f5 f5Var, androidx.compose.foundation.l1 l1Var, androidx.compose.foundation.interaction.j jVar, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        t(function0, function2, g0Var, z10, function22, function23, j5Var, e5Var, f5Var, l1Var, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(Function0 function0, Function2 function2, androidx.compose.ui.g0 g0Var, boolean z10, Function2 function22, Function2 function23, androidx.compose.ui.graphics.j5 j5Var, e5 e5Var, f5 f5Var, d5 d5Var, androidx.compose.foundation.interaction.j jVar, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        u(function0, function2, g0Var, z10, function22, function23, j5Var, e5Var, f5Var, d5Var, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][_][_]]")
    @androidx.compose.runtime.q
    private static final void x(final androidx.compose.ui.g0 g0Var, final Function0<Unit> function0, final boolean z10, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final androidx.compose.ui.text.v4 v4Var, final long j10, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, final androidx.compose.ui.graphics.j5 j5Var, final e5 e5Var, final f5 f5Var, final androidx.compose.foundation.l1 l1Var, final float f10, final androidx.compose.foundation.layout.g8 g8Var, final androidx.compose.foundation.interaction.j jVar, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        int i13;
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(892465622);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function0) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.P(z10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            function24 = function2;
            i12 |= h0VarA0.t0(function24) ? 2048 : 1024;
        } else {
            function24 = function2;
        }
        if ((i10 & 24576) == 0) {
            i12 |= h0VarA0.M(v4Var) ? 16384 : 8192;
        }
        if ((i10 & n.c.f61245m) == 0) {
            i12 |= h0VarA0.U(j10) ? 131072 : 65536;
        }
        if ((i10 & 1572864) == 0) {
            i12 |= h0VarA0.t0(function22) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i12 |= h0VarA0.t0(function23) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i12 |= h0VarA0.M(j5Var) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if ((i10 & 805306368) == 0) {
            i12 |= h0VarA0.M(e5Var) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | (h0VarA0.M(f5Var) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= h0VarA0.M(l1Var) ? 32 : 16;
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
            i13 |= h0VarA0.R(f10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= h0VarA0.M(g8Var) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i13 |= h0VarA0.M(jVar) ? 16384 : 8192;
        }
        int i14 = i13;
        if (h0VarA0.r(((i12 & 306783379) == 306783378 && (i14 & 9363) == 9362) ? false : true, i12 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(892465622, i12, i14, "androidx.compose.material3.Chip (Chip.kt:1957)");
            }
            if (jVar == null) {
                h0VarA0.N(1596346437);
                Object objR0 = h0VarA0.r0();
                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = androidx.compose.foundation.interaction.i.a();
                    h0VarA0.h0(objR0);
                }
                h0VarA0.J();
                jVar2 = (androidx.compose.foundation.interaction.j) objR0;
            } else {
                h0VarA0.N(-1333978926);
                h0VarA0.J();
                jVar2 = jVar;
            }
            Object objR02 = h0VarA0.r0();
            if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = new o5();
                h0VarA0.h0(objR02);
            }
            androidx.compose.runtime.d9 d9VarL = null;
            androidx.compose.ui.g0 g0VarF = androidx.compose.ui.semantics.y.f(g0Var, false, (Function1) objR02, 1, null);
            long jA = e5Var.a(z10);
            if (f5Var == null) {
                h0VarA0.N(1596621344);
            } else {
                h0VarA0.N(-1333969407);
                d9VarL = f5Var.l(z10, jVar2, h0VarA0, ((i12 >> 6) & 14) | ((i14 << 6) & 896));
            }
            h0VarA0.J();
            h0Var2 = h0VarA0;
            int i15 = i12;
            t10.f(function0, g0VarF, z10, j5Var, jA, 0L, 0.0f, d9VarL != null ? ((androidx.compose.ui.unit.i) ((androidx.compose.animation.core.p) d9VarL).getValue()).u() : 0, l1Var, jVar2, androidx.compose.runtime.internal.a0.e(-70915349, true, new b(function24, v4Var, j10, function22, function23, e5Var, z10, f10, g8Var), h0Var2, 54), h0Var2, ((i15 >> 15) & 7168) | ((i15 >> 3) & 14) | (i15 & 896) | ((i14 << 21) & 234881024), 6, 96);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.p5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return x5.B(g0Var, function0, z10, function2, v4Var, j10, function22, function23, j5Var, e5Var, f5Var, l1Var, f10, g8Var, jVar, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][_][_][_]]")
    @androidx.compose.runtime.q
    public static final void y(final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final androidx.compose.ui.text.v4 v4Var, final long j10, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, final long j11, final long j12, final float f10, final androidx.compose.foundation.layout.g8 g8Var, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        long j13;
        long j14;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1105630840);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.M(v4Var) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.U(j10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            function25 = function22;
            i11 |= h0VarA0.t0(function25) ? 2048 : 1024;
        } else {
            function25 = function22;
        }
        if ((i10 & 24576) == 0) {
            function26 = function23;
            i11 |= h0VarA0.t0(function26) ? 16384 : 8192;
        } else {
            function26 = function23;
        }
        if ((196608 & i10) == 0) {
            function27 = function24;
            i11 |= h0VarA0.t0(function27) ? 131072 : 65536;
        } else {
            function27 = function24;
        }
        if ((1572864 & i10) == 0) {
            j13 = j11;
            i11 |= h0VarA0.U(j13) ? 1048576 : 524288;
        } else {
            j13 = j11;
        }
        if ((12582912 & i10) == 0) {
            j14 = j12;
            i11 |= h0VarA0.U(j14) ? 8388608 : 4194304;
        } else {
            j14 = j12;
        }
        if ((100663296 & i10) == 0) {
            i11 |= h0VarA0.R(f10) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if ((i10 & 805306368) == 0) {
            i11 |= h0VarA0.M(g8Var) ? 536870912 : 268435456;
        }
        if (h0VarA0.r((i11 & 306783379) != 306783378, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1105630840, i11, -1, "androidx.compose.material3.ChipContent (Chip.kt:2052)");
            }
            androidx.compose.runtime.y0.g(new androidx.compose.runtime.h6[]{f7.a().e(androidx.compose.ui.graphics.h2.n(j10)), q50.I().e(v4Var)}, androidx.compose.runtime.internal.a0.e(-2130105544, true, new c(f10, g8Var, function26, function25, function27, j13, function2, j14), h0VarA0, 54), h0VarA0, androidx.compose.runtime.h6.f30453i | 48);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.h5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return x5.z(function2, v4Var, j10, function22, function23, function24, j11, j12, f10, g8Var, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(Function2 function2, androidx.compose.ui.text.v4 v4Var, long j10, Function2 function22, Function2 function23, Function2 function24, long j11, long j12, float f10, androidx.compose.foundation.layout.g8 g8Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        y(function2, v4Var, j10, function22, function23, function24, j11, j12, f10, g8Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }
}