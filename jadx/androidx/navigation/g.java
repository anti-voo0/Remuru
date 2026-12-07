package androidx.navigation;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.annotation.c1;
import androidx.navigation.a2;
import androidx.navigation.b4;
import androidx.navigation.t3;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ActivityNavigator.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003 !\"B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ=\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\f\u001a\u00020\u00022\u000e\u0010\u000f\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00038G¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006#"}, d2 = {"Landroidx/navigation/g;", "Landroidx/navigation/t3;", "Landroidx/navigation/g$b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "s", "()Landroidx/navigation/g$b;", "", "p", "()Z", "destination", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "args", "Landroidx/navigation/y2;", "navOptions", "Landroidx/navigation/t3$a;", "navigatorExtras", "Landroidx/navigation/a2;", "v", "(Landroidx/navigation/g$b;Landroid/os/Bundle;Landroidx/navigation/y2;Landroidx/navigation/t3$a;)Landroidx/navigation/a2;", "d", "Landroid/content/Context;", "t", "()Landroid/content/Context;", "Landroid/app/Activity;", "e", "Landroid/app/Activity;", "hostActivity", "f", "b", "c", "a", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@t3.b("activity")
@SourceDebugExtension({"SMAP\nActivityNavigator.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityNavigator.android.kt\nandroidx/navigation/ActivityNavigator\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n*L\n1#1,504:1\n183#2,2:505\n90#3:507\n*S KotlinDebug\n*F\n+ 1 ActivityNavigator.android.kt\nandroidx/navigation/ActivityNavigator\n*L\n46#1:505,2\n96#1:507\n*E\n"})
public class g extends t3<b> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Context f59051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final Activity f59052e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final String f59046g = "android-support-navigation:ActivityNavigator:source";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final String f59047h = "android-support-navigation:ActivityNavigator:current";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final String f59048i = "android-support-navigation:ActivityNavigator:popEnterAnim";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final String f59049j = "android-support-navigation:ActivityNavigator:popExitAnim";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final String f59050k = "ActivityNavigator";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    public static final a f59045f = new a();

    /* JADX INFO: compiled from: ActivityNavigator.android.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Landroidx/navigation/g$a;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "a", "(Landroid/app/Activity;)V", "", "EXTRA_NAV_SOURCE", "Ljava/lang/String;", "EXTRA_NAV_CURRENT", "EXTRA_POP_ENTER_ANIM", "EXTRA_POP_EXIT_ANIM", "LOG_TAG", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @JvmStatic
        public final void a(@qd.l Activity activity) {
            Intrinsics.p(activity, "activity");
            Intent intent = activity.getIntent();
            if (intent == null) {
                return;
            }
            int intExtra = intent.getIntExtra("android-support-navigation:ActivityNavigator:popEnterAnim", -1);
            int intExtra2 = intent.getIntExtra("android-support-navigation:ActivityNavigator:popExitAnim", -1);
            if (intExtra == -1 && intExtra2 == -1) {
                return;
            }
            if (intExtra == -1) {
                intExtra = 0;
            }
            if (intExtra2 == -1) {
                intExtra2 = 0;
            }
            activity.overridePendingTransition(intExtra, intExtra2);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: ActivityNavigator.android.kt */
    @Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0019\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ#\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u001c\u0010\u0015J\u0017\u0010\u001f\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\"\u0010\u0015J\u0017\u0010%\u001a\u00020\u00002\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u000bH\u0016¢\u0006\u0004\b'\u0010(J\u001a\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010)H\u0096\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100R(\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u00101\u001a\u0004\u0018\u00010\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R(\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\b\u00101\u001a\u0004\u0018\u00010\u000b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u0010(R(\u0010;\u001a\u0004\u0018\u00010\u000b2\b\u00101\u001a\u0004\u0018\u00010\u000b8F@BX\u0086\u000e¢\u0006\f\n\u0004\b9\u00107\u001a\u0004\b:\u0010(R(\u0010@\u001a\u0004\u0018\u00010\u001d2\b\u00101\u001a\u0004\u0018\u00010\u001d8F@BX\u0086\u000e¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R(\u0010!\u001a\u0004\u0018\u00010\u000b2\b\u00101\u001a\u0004\u0018\u00010\u000b8F@BX\u0086\u000e¢\u0006\f\n\u0004\bA\u00107\u001a\u0004\bB\u0010(R(\u0010$\u001a\u0004\u0018\u00010#2\b\u00101\u001a\u0004\u0018\u00010#8F@BX\u0086\u000e¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F¨\u0006G"}, d2 = {"Landroidx/navigation/g$b;", "Landroidx/navigation/a2;", "Landroidx/navigation/t3;", "activityNavigator", "<init>", "(Landroidx/navigation/t3;)V", "Landroidx/navigation/u3;", "navigatorProvider", "(Landroidx/navigation/u3;)V", "Landroid/content/Context;", "context", "", "pattern", "B0", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Intent;", "intent", "G0", "(Landroid/content/Intent;)Landroidx/navigation/g$b;", "dataPattern", "F0", "(Ljava/lang/String;)Landroidx/navigation/g$b;", "Landroid/util/AttributeSet;", "attrs", "", "e0", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "packageName", "I0", "Landroid/content/ComponentName;", "name", "D0", "(Landroid/content/ComponentName;)Landroidx/navigation/g$b;", "action", "C0", "Landroid/net/Uri;", "data", "E0", "(Landroid/net/Uri;)Landroidx/navigation/g$b;", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "value", "h", "Landroid/content/Intent;", "z0", "()Landroid/content/Intent;", "i", "Ljava/lang/String;", "y0", "j", "A0", "targetPackage", "k", "Landroid/content/ComponentName;", "w0", "()Landroid/content/ComponentName;", "component", "l", "v0", "m", "Landroid/net/Uri;", "x0", "()Landroid/net/Uri;", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @a2.a(Activity.class)
    @SourceDebugExtension({"SMAP\nActivityNavigator.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityNavigator.android.kt\nandroidx/navigation/ActivityNavigator$Destination\n+ 2 TypedArray.kt\nandroidx/core/content/res/TypedArrayKt\n*L\n1#1,504:1\n233#2,3:505\n*S KotlinDebug\n*F\n+ 1 ActivityNavigator.android.kt\nandroidx/navigation/ActivityNavigator$Destination\n*L\n261#1:505,3\n*E\n"})
    public static class b extends a2 {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.m
        private Intent f59053h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.m
        private String f59054i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @qd.m
        private String f59055j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @qd.m
        private ComponentName f59056k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @qd.m
        private String f59057l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @qd.m
        private Uri f59058m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@qd.l t3<? extends b> activityNavigator) {
            super(activityNavigator);
            Intrinsics.p(activityNavigator, "activityNavigator");
        }

        private final String B0(Context context, String str) {
            if (str == null) {
                return null;
            }
            String packageName = context.getPackageName();
            Intrinsics.o(packageName, "getPackageName(...)");
            return StringsKt.z2(str, "${applicationId}", packageName, false, 4, null);
        }

        @qd.m
        public final String A0() {
            Intent intent = this.f59053h;
            if (intent != null) {
                return intent.getPackage();
            }
            return null;
        }

        @qd.l
        public final b C0(@qd.m String str) {
            if (this.f59053h == null) {
                this.f59053h = new Intent();
            }
            Intent intent = this.f59053h;
            Intrinsics.m(intent);
            intent.setAction(str);
            return this;
        }

        @qd.l
        public final b D0(@qd.m ComponentName componentName) {
            if (this.f59053h == null) {
                this.f59053h = new Intent();
            }
            Intent intent = this.f59053h;
            Intrinsics.m(intent);
            intent.setComponent(componentName);
            return this;
        }

        @qd.l
        public final b E0(@qd.m Uri uri) {
            if (this.f59053h == null) {
                this.f59053h = new Intent();
            }
            Intent intent = this.f59053h;
            Intrinsics.m(intent);
            intent.setData(uri);
            return this;
        }

        @qd.l
        public final b F0(@qd.m String str) {
            this.f59054i = str;
            return this;
        }

        @qd.l
        public final b G0(@qd.m Intent intent) {
            this.f59053h = intent;
            return this;
        }

        @qd.l
        public final b I0(@qd.m String str) {
            if (this.f59053h == null) {
                this.f59053h = new Intent();
            }
            Intent intent = this.f59053h;
            Intrinsics.m(intent);
            intent.setPackage(str);
            return this;
        }

        @Override // androidx.navigation.a2
        @androidx.annotation.i
        public void e0(@qd.l Context context, @qd.l AttributeSet attrs) {
            Intrinsics.p(context, "context");
            Intrinsics.p(attrs, "attrs");
            super.e0(context, attrs);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, b4.c.f58670a);
            Intrinsics.o(typedArrayObtainAttributes, "obtainAttributes(...)");
            I0(B0(context, typedArrayObtainAttributes.getString(b4.c.f58675f)));
            String string = typedArrayObtainAttributes.getString(b4.c.f58671b);
            if (string != null) {
                if (string.charAt(0) == '.') {
                    string = context.getPackageName() + string;
                }
                D0(new ComponentName(context, string));
            }
            C0(typedArrayObtainAttributes.getString(b4.c.f58672c));
            String strB0 = B0(context, typedArrayObtainAttributes.getString(b4.c.f58673d));
            if (strB0 != null) {
                E0(Uri.parse(strB0));
            }
            this.f59054i = B0(context, typedArrayObtainAttributes.getString(b4.c.f58674e));
            typedArrayObtainAttributes.recycle();
        }

        @Override // androidx.navigation.a2
        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && (obj instanceof b) && super.equals(obj)) {
                Intent intent = this.f59053h;
                if ((intent != null ? intent.filterEquals(((b) obj).f59053h) : ((b) obj).f59053h == null) && Intrinsics.g(this.f59054i, ((b) obj).f59054i)) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.navigation.a2
        public int hashCode() {
            int iHashCode = super.hashCode() * 31;
            Intent intent = this.f59053h;
            int iFilterHashCode = (iHashCode + (intent != null ? intent.filterHashCode() : 0)) * 31;
            String str = this.f59054i;
            return iFilterHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // androidx.navigation.a2
        @qd.l
        public String toString() {
            ComponentName componentNameW0 = w0();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(super.toString());
            if (componentNameW0 != null) {
                sb2.append(" class=");
                sb2.append(componentNameW0.getClassName());
            } else {
                String strV0 = v0();
                if (strV0 != null) {
                    sb2.append(" action=");
                    sb2.append(strV0);
                }
            }
            String string = sb2.toString();
            Intrinsics.o(string, "toString(...)");
            return string;
        }

        @qd.m
        public final String v0() {
            Intent intent = this.f59053h;
            if (intent != null) {
                return intent.getAction();
            }
            return null;
        }

        @qd.m
        public final ComponentName w0() {
            Intent intent = this.f59053h;
            if (intent != null) {
                return intent.getComponent();
            }
            return null;
        }

        @qd.m
        public final Uri x0() {
            Intent intent = this.f59053h;
            if (intent != null) {
                return intent.getData();
            }
            return null;
        }

        @qd.m
        public final String y0() {
            return this.f59054i;
        }

        @qd.m
        public final Intent z0() {
            return this.f59053h;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@qd.l u3 navigatorProvider) {
            super((t3<? extends a2>) navigatorProvider.e(g.class));
            Intrinsics.p(navigatorProvider, "navigatorProvider");
        }
    }

    /* JADX INFO: compiled from: ActivityNavigator.android.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001\bB\u001b\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/navigation/g$c;", "Landroidx/navigation/t3$a;", "", "flags", "Landroidx/core/app/g;", "activityOptions", "<init>", "(ILandroidx/core/app/g;)V", "a", "I", "b", "()I", "Landroidx/core/app/g;", "()Landroidx/core/app/g;", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c implements t3.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f59059a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private final androidx.core.app.g f59060b;

        /* JADX INFO: compiled from: ActivityNavigator.android.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/navigation/g$c$a;", "", "<init>", "()V", "", "flags", "a", "(I)Landroidx/navigation/g$c$a;", "Landroidx/core/app/g;", "activityOptions", "c", "(Landroidx/core/app/g;)Landroidx/navigation/g$c$a;", "Landroidx/navigation/g$c;", "b", "()Landroidx/navigation/g$c;", "I", "Landroidx/core/app/g;", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f59061a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @qd.m
            private androidx.core.app.g f59062b;

            @qd.l
            public final a a(int i10) {
                this.f59061a = i10 | this.f59061a;
                return this;
            }

            @qd.l
            public final c b() {
                return new c(this.f59061a, this.f59062b);
            }

            @qd.l
            public final a c(@qd.l androidx.core.app.g activityOptions) {
                Intrinsics.p(activityOptions, "activityOptions");
                this.f59062b = activityOptions;
                return this;
            }
        }

        public c(int i10, @qd.m androidx.core.app.g gVar) {
            this.f59059a = i10;
            this.f59060b = gVar;
        }

        @qd.m
        public final androidx.core.app.g a() {
            return this.f59060b;
        }

        public final int b() {
            return this.f59059a;
        }
    }

    public g(@qd.l Context context) {
        Object next;
        Intrinsics.p(context, "context");
        this.f59051d = context;
        Iterator it = SequencesKt.t(context, new f()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((Context) next) instanceof Activity) {
                    break;
                }
            }
        }
        this.f59052e = (Activity) next;
    }

    @JvmStatic
    public static final void r(@qd.l Activity activity) {
        f59045f.a(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Context u(Context it) {
        Intrinsics.p(it, "it");
        if (it instanceof ContextWrapper) {
            return ((ContextWrapper) it).getBaseContext();
        }
        return null;
    }

    @Override // androidx.navigation.t3
    public /* bridge */ /* synthetic */ a2 g(a2 a2Var, Bundle bundle, y2 y2Var, t3.a aVar) {
        v((b) a2Var, bundle, y2Var, aVar);
        return null;
    }

    @Override // androidx.navigation.t3
    public boolean p() {
        Activity activity = this.f59052e;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }

    @Override // androidx.navigation.t3
    @qd.l
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public b c() {
        return new b(this);
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final Context t() {
        return this.f59051d;
    }

    @qd.m
    public a2 v(@qd.l b destination, @qd.m Bundle bundle, @qd.m y2 y2Var, @qd.m t3.a aVar) {
        androidx.core.app.g gVarA;
        Intent intent;
        int intExtra;
        Intrinsics.p(destination, "destination");
        if (destination.z0() == null) {
            throw new IllegalStateException(("Destination " + destination.E() + " does not have an Intent set.").toString());
        }
        Intent intent2 = new Intent(destination.z0());
        if (bundle != null) {
            intent2.putExtras(bundle);
            String strY0 = destination.y0();
            if (strY0 != null && strY0.length() != 0) {
                StringBuffer stringBuffer = new StringBuffer();
                Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(strY0);
                while (matcher.find()) {
                    String strGroup = matcher.group(1);
                    Intrinsics.m(strGroup);
                    if (!bundle.containsKey(strGroup)) {
                        throw new IllegalArgumentException(("Could not find " + strGroup + " in " + bundle + " to fill data pattern " + strY0).toString());
                    }
                    matcher.appendReplacement(stringBuffer, "");
                    k0 k0Var = destination.s().get(strGroup);
                    g3<Object> g3VarB = k0Var != null ? k0Var.b() : null;
                    stringBuffer.append(g3VarB != null ? g3VarB.l(g3VarB.b(bundle, strGroup)) : Uri.encode(String.valueOf(bundle.get(strGroup))));
                }
                matcher.appendTail(stringBuffer);
                intent2.setData(Uri.parse(stringBuffer.toString()));
            }
        }
        boolean z10 = aVar instanceof c;
        if (z10) {
            intent2.addFlags(((c) aVar).b());
        }
        if (this.f59052e == null) {
            intent2.addFlags(268435456);
        }
        if (y2Var != null && y2Var.k()) {
            intent2.addFlags(536870912);
        }
        Activity activity = this.f59052e;
        if (activity != null && (intent = activity.getIntent()) != null && (intExtra = intent.getIntExtra("android-support-navigation:ActivityNavigator:current", 0)) != 0) {
            intent2.putExtra("android-support-navigation:ActivityNavigator:source", intExtra);
        }
        intent2.putExtra("android-support-navigation:ActivityNavigator:current", destination.E());
        Resources resources = this.f59051d.getResources();
        if (y2Var != null) {
            int iC = y2Var.c();
            int iD = y2Var.d();
            if ((iC <= 0 || !Intrinsics.g(resources.getResourceTypeName(iC), "animator")) && (iD <= 0 || !Intrinsics.g(resources.getResourceTypeName(iD), "animator"))) {
                intent2.putExtra("android-support-navigation:ActivityNavigator:popEnterAnim", iC);
                Intrinsics.m(intent2.putExtra("android-support-navigation:ActivityNavigator:popExitAnim", iD));
            } else {
                resources.getResourceName(iC);
                resources.getResourceName(iD);
                destination.toString();
            }
        }
        if (!z10 || (gVarA = ((c) aVar).a()) == null) {
            this.f59051d.startActivity(intent2);
        } else {
            androidx.core.content.e.startActivity(this.f59051d, intent2, gVarA.p());
        }
        if (y2Var != null && this.f59052e != null) {
            int iA = y2Var.a();
            int iB = y2Var.b();
            if ((iA > 0 && Intrinsics.g(resources.getResourceTypeName(iA), "animator")) || (iB > 0 && Intrinsics.g(resources.getResourceTypeName(iB), "animator"))) {
                resources.getResourceName(iA);
                resources.getResourceName(iB);
                destination.toString();
                return null;
            }
            if (iA >= 0 || iB >= 0) {
                if (iA < 0) {
                    iA = 0;
                }
                this.f59052e.overridePendingTransition(iA, iB >= 0 ? iB : 0);
            }
        }
        return null;
    }
}