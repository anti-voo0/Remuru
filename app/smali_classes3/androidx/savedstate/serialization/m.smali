.class public final Landroidx/savedstate/serialization/m;
.super Lkotlinx/serialization/encoding/b;
.source "SavedStateEncoder.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSavedStateEncoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateEncoder.kt\nandroidx/savedstate/serialization/SavedStateEncoder\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 3 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt$savedState$1\n*L\n1#1,281:1\n90#2:282\n90#2:283\n106#2:284\n106#2:285\n106#2:286\n106#2:287\n106#2:288\n106#2:289\n106#2:290\n106#2:291\n106#2:292\n106#2:293\n106#2:294\n106#2:295\n106#2:296\n106#2:297\n106#2:298\n106#2:299\n106#2:300\n106#2:301\n106#2:302\n106#2:303\n106#2:324\n106#2:326\n90#2:327\n106#2:328\n27#3:304\n46#3:305\n32#3,4:306\n31#3,7:316\n126#4:310\n153#4,3:311\n37#5,2:314\n1#6:323\n46#7:325\n*S KotlinDebug\n*F\n+ 1 SavedStateEncoder.kt\nandroidx/savedstate/serialization/SavedStateEncoder\n*L\n108#1:282\n111#1:283\n122#1:284\n126#1:285\n130#1:286\n134#1:287\n138#1:288\n142#1:289\n146#1:290\n150#1:291\n154#1:292\n158#1:293\n162#1:294\n166#1:295\n170#1:296\n174#1:297\n178#1:298\n182#1:299\n186#1:300\n190#1:301\n194#1:302\n198#1:303\n211#1:324\n212#1:326\n229#1:327\n234#1:328\n211#1:304\n211#1:305\n211#1:306,4\n211#1:316,7\n211#1:310\n211#1:311,3\n211#1:314,2\n211#1:323\n211#1:325\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00c2\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u0018\n\u0002\u0008\u0002\n\u0002\u0010\u0019\n\u0002\u0008\u0002\n\u0002\u0010\u0013\n\u0002\u0008\u0002\n\u0002\u0010\u0014\n\u0002\u0008\u0002\n\u0002\u0010\u0015\n\u0002\u0008\u0002\n\u0002\u0010\u0016\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0008\n\u0002\u0010\u0005\n\u0002\u0008\u0002\n\u0002\u0010\n\n\u0002\u0008\u0004\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0010\u0006\n\u0002\u0008\u0002\n\u0002\u0010\u000c\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J#\u0010\u000c\u001a\u00020\u000b2\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u000b2\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\u000b2\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\t0\u000eH\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u001aH\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020 H\u0002\u00a2\u0006\u0004\u0008!\u0010\"J\u0017\u0010$\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020#H\u0002\u00a2\u0006\u0004\u0008$\u0010%J\u001d\u0010\'\u001a\u00020\u000b2\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\t0&H\u0002\u00a2\u0006\u0004\u0008\'\u0010(J+\u0010+\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010*\u001a\u00020)2\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0002\u00a2\u0006\u0004\u0008+\u0010,J+\u00101\u001a\u000200\"\u0004\u0008\u0000\u0010-2\u000c\u0010/\u001a\u0008\u0012\u0004\u0012\u00028\u00000.2\u0006\u0010\u0010\u001a\u00028\u0000H\u0002\u00a2\u0006\u0004\u00081\u00102J\u001f\u00104\u001a\u0002002\u0006\u0010*\u001a\u00020)2\u0006\u00103\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u00084\u00105J\u001f\u00106\u001a\u0002002\u0006\u0010*\u001a\u00020)2\u0006\u00103\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u00086\u00105J\u0017\u00107\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u000200H\u0016\u00a2\u0006\u0004\u00087\u00108J\u0017\u0010:\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u000209H\u0016\u00a2\u0006\u0004\u0008:\u0010;J\u0017\u0010=\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020<H\u0016\u00a2\u0006\u0004\u0008=\u0010>J\u0017\u0010?\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008?\u0010@J\u0017\u0010B\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020AH\u0016\u00a2\u0006\u0004\u0008B\u0010CJ\u0017\u0010E\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020DH\u0016\u00a2\u0006\u0004\u0008E\u0010FJ\u0017\u0010H\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020GH\u0016\u00a2\u0006\u0004\u0008H\u0010IJ\u0017\u0010K\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020JH\u0016\u00a2\u0006\u0004\u0008K\u0010LJ\u0017\u0010M\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008M\u0010NJ\u001f\u0010P\u001a\u00020\u000b2\u0006\u0010O\u001a\u00020)2\u0006\u00103\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008P\u0010QJ\u000f\u0010R\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008R\u0010SJ\u0017\u0010U\u001a\u00020T2\u0006\u0010*\u001a\u00020)H\u0016\u00a2\u0006\u0004\u0008U\u0010VJ+\u0010W\u001a\u00020\u000b\"\u0004\u0008\u0000\u0010-2\u000c\u0010/\u001a\u0008\u0012\u0004\u0012\u00028\u00000.2\u0006\u0010\u0010\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008W\u0010XR\u001e\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008Y\u0010Z\u001a\u0004\u0008[\u0010\\R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008U\u0010]R$\u0010a\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t8\u0000@BX\u0080\u000e\u00a2\u0006\u000c\n\u0004\u0008^\u0010_\u001a\u0004\u0008-\u0010`R\u001a\u0010e\u001a\u00020b8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008W\u0010c\u001a\u0004\u0008Y\u0010d\u00a8\u0006f"
    }
    d2 = {
        "Landroidx/savedstate/serialization/m;",
        "Lkotlinx/serialization/encoding/b;",
        "Landroid/os/Bundle;",
        "Landroidx/savedstate/SavedState;",
        "savedState",
        "Landroidx/savedstate/serialization/h;",
        "configuration",
        "<init>",
        "(Landroid/os/Bundle;Landroidx/savedstate/serialization/h;)V",
        "",
        "elementName",
        "",
        "I",
        "(Landroid/os/Bundle;Ljava/lang/String;)V",
        "",
        "",
        "value",
        "P",
        "(Ljava/util/List;)V",
        "S",
        "",
        "J",
        "([Z)V",
        "",
        "K",
        "([C)V",
        "",
        "L",
        "([D)V",
        "",
        "M",
        "([F)V",
        "",
        "O",
        "([I)V",
        "",
        "Q",
        "([J)V",
        "",
        "R",
        "([Ljava/lang/String;)V",
        "Lkotlinx/serialization/descriptors/f;",
        "descriptor",
        "V",
        "(Landroidx/savedstate/serialization/h;Lkotlinx/serialization/descriptors/f;Landroid/os/Bundle;)V",
        "T",
        "Lkotlinx/serialization/b0;",
        "serializer",
        "",
        "N",
        "(Lkotlinx/serialization/b0;Ljava/lang/Object;)Z",
        "index",
        "p",
        "(Lkotlinx/serialization/descriptors/f;I)Z",
        "G",
        "k",
        "(Z)V",
        "",
        "e",
        "(B)V",
        "",
        "j",
        "(S)V",
        "q",
        "(I)V",
        "",
        "z",
        "(J)V",
        "",
        "l",
        "(F)V",
        "",
        "v",
        "(D)V",
        "",
        "C",
        "(C)V",
        "t",
        "(Ljava/lang/String;)V",
        "enumDescriptor",
        "f",
        "(Lkotlinx/serialization/descriptors/f;I)V",
        "A",
        "()V",
        "Lkotlinx/serialization/encoding/e;",
        "b",
        "(Lkotlinx/serialization/descriptors/f;)Lkotlinx/serialization/encoding/e;",
        "d",
        "(Lkotlinx/serialization/b0;Ljava/lang/Object;)V",
        "a",
        "Landroid/os/Bundle;",
        "U",
        "()Landroid/os/Bundle;",
        "Landroidx/savedstate/serialization/h;",
        "c",
        "Ljava/lang/String;",
        "()Ljava/lang/String;",
        "key",
        "Lkotlinx/serialization/modules/f;",
        "Lkotlinx/serialization/modules/f;",
        "()Lkotlinx/serialization/modules/f;",
        "serializersModule",
        "savedstate_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSavedStateEncoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateEncoder.kt\nandroidx/savedstate/serialization/SavedStateEncoder\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 3 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt$savedState$1\n*L\n1#1,281:1\n90#2:282\n90#2:283\n106#2:284\n106#2:285\n106#2:286\n106#2:287\n106#2:288\n106#2:289\n106#2:290\n106#2:291\n106#2:292\n106#2:293\n106#2:294\n106#2:295\n106#2:296\n106#2:297\n106#2:298\n106#2:299\n106#2:300\n106#2:301\n106#2:302\n106#2:303\n106#2:324\n106#2:326\n90#2:327\n106#2:328\n27#3:304\n46#3:305\n32#3,4:306\n31#3,7:316\n126#4:310\n153#4,3:311\n37#5,2:314\n1#6:323\n46#7:325\n*S KotlinDebug\n*F\n+ 1 SavedStateEncoder.kt\nandroidx/savedstate/serialization/SavedStateEncoder\n*L\n108#1:282\n111#1:283\n122#1:284\n126#1:285\n130#1:286\n134#1:287\n138#1:288\n142#1:289\n146#1:290\n150#1:291\n154#1:292\n158#1:293\n162#1:294\n166#1:295\n170#1:296\n174#1:297\n178#1:298\n182#1:299\n186#1:300\n190#1:301\n194#1:302\n198#1:303\n211#1:324\n212#1:326\n229#1:327\n234#1:328\n211#1:304\n211#1:305\n211#1:306,4\n211#1:316,7\n211#1:310\n211#1:311,3\n211#1:314,2\n211#1:323\n211#1:325\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Landroid/os/Bundle;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/savedstate/serialization/h;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Lkotlinx/serialization/modules/f;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/os/Bundle;Landroidx/savedstate/serialization/h;)V
    .locals 1
    .param p1    # Landroid/os/Bundle;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/savedstate/serialization/h;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "savedState"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "configuration"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    iput-object p1, p0, Landroidx/savedstate/serialization/m;->a:Landroid/os/Bundle;

    .line 16
    iput-object p2, p0, Landroidx/savedstate/serialization/m;->b:Landroidx/savedstate/serialization/h;

    .line 18
    const-string p1, ""

    .line 20
    iput-object p1, p0, Landroidx/savedstate/serialization/m;->c:Ljava/lang/String;

    .line 22
    invoke-virtual {p2}, Landroidx/savedstate/serialization/h;->c()Lkotlinx/serialization/modules/f;

    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, Landroidx/savedstate/serialization/m;->d:Lkotlinx/serialization/modules/f;

    .line 28
    return-void
.end method

.method private final I(Landroid/os/Bundle;Ljava/lang/String;)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/m;->b:Landroidx/savedstate/serialization/h;

    .line 3
    invoke-virtual {v0}, Landroidx/savedstate/serialization/h;->a()I

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ne v0, v1, :cond_1

    .line 10
    const-string v0, "source"

    .line 12
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    const-string v0, "type"

    .line 17
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 20
    move-result v1

    .line 21
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    move-result v2

    .line 25
    if-eqz v1, :cond_1

    .line 27
    if-nez v2, :cond_0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-static {p1, v0}, Landroidx/savedstate/f;->u0(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;

    .line 33
    move-result-object p1

    .line 34
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 36
    const-string v1, "SavedStateEncoder for "

    .line 38
    const-string v2, " has property \'"

    .line 40
    const-string v3, "\' that conflicts with the class discriminator. You can rename a property with @SerialName annotation."

    .line 42
    invoke-static {v1, p1, v2, p2, v3}, Landroidx/camera/camera2/internal/compat/f0;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 45
    move-result-object p1

    .line 46
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 49
    throw v0

    .line 50
    :cond_1
    :goto_0
    return-void
.end method

.method private final J([Z)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/m;->a:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/m;->c:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1, p1}, Landroidx/savedstate/n;->j(Landroid/os/Bundle;Ljava/lang/String;[Z)V

    .line 13
    return-void
.end method

.method private final K([C)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/m;->a:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/m;->c:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1, p1}, Landroidx/savedstate/n;->l(Landroid/os/Bundle;Ljava/lang/String;[C)V

    .line 13
    return-void
.end method

.method private final L([D)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/m;->a:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/m;->c:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1, p1}, Landroidx/savedstate/n;->q(Landroid/os/Bundle;Ljava/lang/String;[D)V

    .line 13
    return-void
.end method

.method private final M([F)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/m;->a:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/m;->c:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1, p1}, Landroidx/savedstate/n;->s(Landroid/os/Bundle;Ljava/lang/String;[F)V

    .line 13
    return-void
.end method

.method private final N(Lkotlinx/serialization/b0;Ljava/lang/Object;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/serialization/b0<",
            "-TT;>;TT;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/savedstate/serialization/o;->a(Landroidx/savedstate/serialization/m;Lkotlinx/serialization/b0;Ljava/lang/Object;)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_9

    .line 7
    invoke-interface {p1}, Lkotlinx/serialization/b0;->a()Lkotlinx/serialization/descriptors/f;

    .line 10
    move-result-object p1

    .line 11
    invoke-static {}, Landroidx/savedstate/serialization/d;->f()Lkotlinx/serialization/descriptors/f;

    .line 14
    move-result-object v0

    .line 15
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    const-string p1, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Int>"

    .line 23
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    check-cast p2, Ljava/util/List;

    .line 28
    invoke-direct {p0, p2}, Landroidx/savedstate/serialization/m;->P(Ljava/util/List;)V

    .line 31
    goto/16 :goto_0

    .line 33
    :cond_0
    invoke-static {}, Landroidx/savedstate/serialization/d;->j()Lkotlinx/serialization/descriptors/f;

    .line 36
    move-result-object v0

    .line 37
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_1

    .line 43
    const-string p1, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>"

    .line 45
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    check-cast p2, Ljava/util/List;

    .line 50
    invoke-direct {p0, p2}, Landroidx/savedstate/serialization/m;->S(Ljava/util/List;)V

    .line 53
    goto/16 :goto_0

    .line 55
    :cond_1
    invoke-static {}, Landroidx/savedstate/serialization/d;->a()Lkotlinx/serialization/descriptors/f;

    .line 58
    move-result-object v0

    .line 59
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_2

    .line 65
    const-string p1, "null cannot be cast to non-null type kotlin.BooleanArray"

    .line 67
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    check-cast p2, [Z

    .line 72
    invoke-direct {p0, p2}, Landroidx/savedstate/serialization/m;->J([Z)V

    .line 75
    goto/16 :goto_0

    .line 77
    :cond_2
    invoke-static {}, Landroidx/savedstate/serialization/d;->b()Lkotlinx/serialization/descriptors/f;

    .line 80
    move-result-object v0

    .line 81
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_3

    .line 87
    const-string p1, "null cannot be cast to non-null type kotlin.CharArray"

    .line 89
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    check-cast p2, [C

    .line 94
    invoke-direct {p0, p2}, Landroidx/savedstate/serialization/m;->K([C)V

    .line 97
    goto :goto_0

    .line 98
    :cond_3
    invoke-static {}, Landroidx/savedstate/serialization/d;->c()Lkotlinx/serialization/descriptors/f;

    .line 101
    move-result-object v0

    .line 102
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 105
    move-result v0

    .line 106
    if-eqz v0, :cond_4

    .line 108
    const-string p1, "null cannot be cast to non-null type kotlin.DoubleArray"

    .line 110
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 113
    check-cast p2, [D

    .line 115
    invoke-direct {p0, p2}, Landroidx/savedstate/serialization/m;->L([D)V

    .line 118
    goto :goto_0

    .line 119
    :cond_4
    invoke-static {}, Landroidx/savedstate/serialization/d;->d()Lkotlinx/serialization/descriptors/f;

    .line 122
    move-result-object v0

    .line 123
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 126
    move-result v0

    .line 127
    if-eqz v0, :cond_5

    .line 129
    const-string p1, "null cannot be cast to non-null type kotlin.FloatArray"

    .line 131
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 134
    check-cast p2, [F

    .line 136
    invoke-direct {p0, p2}, Landroidx/savedstate/serialization/m;->M([F)V

    .line 139
    goto :goto_0

    .line 140
    :cond_5
    invoke-static {}, Landroidx/savedstate/serialization/d;->e()Lkotlinx/serialization/descriptors/f;

    .line 143
    move-result-object v0

    .line 144
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 147
    move-result v0

    .line 148
    if-eqz v0, :cond_6

    .line 150
    const-string p1, "null cannot be cast to non-null type kotlin.IntArray"

    .line 152
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 155
    check-cast p2, [I

    .line 157
    invoke-direct {p0, p2}, Landroidx/savedstate/serialization/m;->O([I)V

    .line 160
    goto :goto_0

    .line 161
    :cond_6
    invoke-static {}, Landroidx/savedstate/serialization/d;->g()Lkotlinx/serialization/descriptors/f;

    .line 164
    move-result-object v0

    .line 165
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 168
    move-result v0

    .line 169
    if-eqz v0, :cond_7

    .line 171
    const-string p1, "null cannot be cast to non-null type kotlin.LongArray"

    .line 173
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 176
    check-cast p2, [J

    .line 178
    invoke-direct {p0, p2}, Landroidx/savedstate/serialization/m;->Q([J)V

    .line 181
    goto :goto_0

    .line 182
    :cond_7
    invoke-static {}, Landroidx/savedstate/serialization/d;->h()Lkotlinx/serialization/descriptors/f;

    .line 185
    move-result-object v0

    .line 186
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 189
    move-result p1

    .line 190
    if-eqz p1, :cond_8

    .line 192
    const-string p1, "null cannot be cast to non-null type kotlin.Array<kotlin.String>"

    .line 194
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 197
    check-cast p2, [Ljava/lang/String;

    .line 199
    invoke-direct {p0, p2}, Landroidx/savedstate/serialization/m;->R([Ljava/lang/String;)V

    .line 202
    goto :goto_0

    .line 203
    :cond_8
    const/4 p1, 0x0

    .line 204
    return p1

    .line 205
    :cond_9
    :goto_0
    const/4 p1, 0x1

    .line 206
    return p1
.end method

.method private final O([I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/m;->a:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/m;->c:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1, p1}, Landroidx/savedstate/n;->u(Landroid/os/Bundle;Ljava/lang/String;[I)V

    .line 13
    return-void
.end method

.method private final P(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/m;->a:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/m;->c:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1, p1}, Landroidx/savedstate/n;->v(Landroid/os/Bundle;Ljava/lang/String;Ljava/util/List;)V

    .line 13
    return-void
.end method

.method private final Q([J)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/m;->a:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/m;->c:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1, p1}, Landroidx/savedstate/n;->y(Landroid/os/Bundle;Ljava/lang/String;[J)V

    .line 13
    return-void
.end method

.method private final R([Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/m;->a:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/m;->c:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1, p1}, Landroidx/savedstate/n;->K(Landroid/os/Bundle;Ljava/lang/String;[Ljava/lang/String;)V

    .line 13
    return-void
.end method

.method private final S(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/m;->a:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/m;->c:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1, p1}, Landroidx/savedstate/n;->L(Landroid/os/Bundle;Ljava/lang/String;Ljava/util/List;)V

    .line 13
    return-void
.end method

.method private final V(Landroidx/savedstate/serialization/h;Lkotlinx/serialization/descriptors/f;Landroid/os/Bundle;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/savedstate/serialization/h;->a()I

    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p1, v0, :cond_0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const-string p1, "source"

    .line 11
    invoke-static {p3, p1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    const-string p1, "type"

    .line 16
    invoke-virtual {p3, p1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    invoke-interface {p2}, Lkotlinx/serialization/descriptors/f;->U()Lkotlinx/serialization/descriptors/n;

    .line 26
    move-result-object v0

    .line 27
    sget-object v1, Lkotlinx/serialization/descriptors/o$a;->a:Lkotlinx/serialization/descriptors/o$a;

    .line 29
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_3

    .line 35
    invoke-interface {p2}, Lkotlinx/serialization/descriptors/f;->U()Lkotlinx/serialization/descriptors/n;

    .line 38
    move-result-object v0

    .line 39
    sget-object v1, Lkotlinx/serialization/descriptors/o$d;->a:Lkotlinx/serialization/descriptors/o$d;

    .line 41
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_2

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    :goto_0
    return-void

    .line 49
    :cond_3
    :goto_1
    invoke-interface {p2}, Lkotlinx/serialization/descriptors/f;->h()Ljava/lang/String;

    .line 52
    move-result-object p2

    .line 53
    invoke-static {p3, p1, p2}, Landroidx/savedstate/n;->J(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V

    .line 56
    return-void
.end method


# virtual methods
.method public A()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/m;->a:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/m;->c:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1}, Landroidx/savedstate/n;->z(Landroid/os/Bundle;Ljava/lang/String;)V

    .line 13
    return-void
.end method

.method public C(C)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/m;->a:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/m;->c:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1, p1}, Landroidx/savedstate/n;->k(Landroid/os/Bundle;Ljava/lang/String;C)V

    .line 13
    return-void
.end method

.method public G(Lkotlinx/serialization/descriptors/f;I)Z
    .locals 1
    .param p1    # Lkotlinx/serialization/descriptors/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "descriptor"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-interface {p1, p2}, Lkotlinx/serialization/descriptors/f;->f(I)Ljava/lang/String;

    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Landroidx/savedstate/serialization/m;->c:Ljava/lang/String;

    .line 12
    iget-object p2, p0, Landroidx/savedstate/serialization/m;->a:Landroid/os/Bundle;

    .line 14
    invoke-direct {p0, p2, p1}, Landroidx/savedstate/serialization/m;->I(Landroid/os/Bundle;Ljava/lang/String;)V

    .line 17
    const/4 p1, 0x1

    .line 18
    return p1
.end method

.method public final T()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/m;->c:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final U()Landroid/os/Bundle;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/m;->a:Landroid/os/Bundle;

    .line 3
    return-object v0
.end method

.method public a()Lkotlinx/serialization/modules/f;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/m;->d:Lkotlinx/serialization/modules/f;

    .line 3
    return-object v0
.end method

.method public b(Lkotlinx/serialization/descriptors/f;)Lkotlinx/serialization/encoding/e;
    .locals 3
    .param p1    # Lkotlinx/serialization/descriptors/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "descriptor"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/savedstate/serialization/m;->c:Ljava/lang/String;

    .line 8
    const-string v1, ""

    .line 10
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    iget-object v0, p0, Landroidx/savedstate/serialization/m;->b:Landroidx/savedstate/serialization/h;

    .line 18
    iget-object v1, p0, Landroidx/savedstate/serialization/m;->a:Landroid/os/Bundle;

    .line 20
    invoke-direct {p0, v0, p1, v1}, Landroidx/savedstate/serialization/m;->V(Landroidx/savedstate/serialization/h;Lkotlinx/serialization/descriptors/f;Landroid/os/Bundle;)V

    .line 23
    return-object p0

    .line 24
    :cond_0
    invoke-static {}, Lkotlin/collections/MapsKt;->z()Ljava/util/Map;

    .line 27
    const/4 v0, 0x0

    .line 28
    new-array v0, v0, [Lkotlin/Pair;

    .line 30
    array-length v1, v0

    .line 31
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 34
    move-result-object v0

    .line 35
    check-cast v0, [Lkotlin/Pair;

    .line 37
    invoke-static {v0}, Landroidx/core/os/e;->b([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 40
    move-result-object v0

    .line 41
    iget-object v1, p0, Landroidx/savedstate/serialization/m;->a:Landroid/os/Bundle;

    .line 43
    const-string v2, "source"

    .line 45
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    iget-object v2, p0, Landroidx/savedstate/serialization/m;->c:Ljava/lang/String;

    .line 50
    invoke-static {v1, v2, v0}, Landroidx/savedstate/n;->D(Landroid/os/Bundle;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 53
    iget-object v1, p0, Landroidx/savedstate/serialization/m;->b:Landroidx/savedstate/serialization/h;

    .line 55
    invoke-direct {p0, v1, p1, v0}, Landroidx/savedstate/serialization/m;->V(Landroidx/savedstate/serialization/h;Lkotlinx/serialization/descriptors/f;Landroid/os/Bundle;)V

    .line 58
    new-instance p1, Landroidx/savedstate/serialization/m;

    .line 60
    iget-object v1, p0, Landroidx/savedstate/serialization/m;->b:Landroidx/savedstate/serialization/h;

    .line 62
    invoke-direct {p1, v0, v1}, Landroidx/savedstate/serialization/m;-><init>(Landroid/os/Bundle;Landroidx/savedstate/serialization/h;)V

    .line 65
    return-object p1
.end method

.method public d(Lkotlinx/serialization/b0;Ljava/lang/Object;)V
    .locals 1
    .param p1    # Lkotlinx/serialization/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/serialization/b0<",
            "-TT;>;TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "serializer"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0, p1, p2}, Landroidx/savedstate/serialization/m;->N(Lkotlinx/serialization/b0;Ljava/lang/Object;)Z

    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 12
    invoke-static {p0, p1, p2}, Lkotlinx/serialization/encoding/h$a;->d(Lkotlinx/serialization/encoding/h;Lkotlinx/serialization/b0;Ljava/lang/Object;)V

    .line 15
    :cond_0
    return-void
.end method

.method public e(B)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/m;->a:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/m;->c:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1, p1}, Landroidx/savedstate/n;->t(Landroid/os/Bundle;Ljava/lang/String;I)V

    .line 13
    return-void
.end method

.method public f(Lkotlinx/serialization/descriptors/f;I)V
    .locals 1
    .param p1    # Lkotlinx/serialization/descriptors/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "enumDescriptor"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object p1, p0, Landroidx/savedstate/serialization/m;->a:Landroid/os/Bundle;

    .line 8
    const-string v0, "source"

    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    iget-object v0, p0, Landroidx/savedstate/serialization/m;->c:Ljava/lang/String;

    .line 15
    invoke-static {p1, v0, p2}, Landroidx/savedstate/n;->t(Landroid/os/Bundle;Ljava/lang/String;I)V

    .line 18
    return-void
.end method

.method public j(S)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/m;->a:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/m;->c:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1, p1}, Landroidx/savedstate/n;->t(Landroid/os/Bundle;Ljava/lang/String;I)V

    .line 13
    return-void
.end method

.method public k(Z)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/m;->a:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/m;->c:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1, p1}, Landroidx/savedstate/n;->i(Landroid/os/Bundle;Ljava/lang/String;Z)V

    .line 13
    return-void
.end method

.method public l(F)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/m;->a:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/m;->c:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1, p1}, Landroidx/savedstate/n;->r(Landroid/os/Bundle;Ljava/lang/String;F)V

    .line 13
    return-void
.end method

.method public p(Lkotlinx/serialization/descriptors/f;I)Z
    .locals 0
    .param p1    # Lkotlinx/serialization/descriptors/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string p2, "descriptor"

    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object p1, p0, Landroidx/savedstate/serialization/m;->b:Landroidx/savedstate/serialization/h;

    .line 8
    invoke-virtual {p1}, Landroidx/savedstate/serialization/h;->b()Z

    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method public q(I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/m;->a:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/m;->c:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1, p1}, Landroidx/savedstate/n;->t(Landroid/os/Bundle;Ljava/lang/String;I)V

    .line 13
    return-void
.end method

.method public t(Ljava/lang/String;)V
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "value"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/savedstate/serialization/m;->a:Landroid/os/Bundle;

    .line 8
    const-string v1, "source"

    .line 10
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    iget-object v1, p0, Landroidx/savedstate/serialization/m;->c:Ljava/lang/String;

    .line 15
    invoke-static {v0, v1, p1}, Landroidx/savedstate/n;->J(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    return-void
.end method

.method public v(D)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/m;->a:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/m;->c:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1, p1, p2}, Landroidx/savedstate/n;->p(Landroid/os/Bundle;Ljava/lang/String;D)V

    .line 13
    return-void
.end method

.method public z(J)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/m;->a:Landroid/os/Bundle;

    .line 3
    const-string v1, "source"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/savedstate/serialization/m;->c:Ljava/lang/String;

    .line 10
    invoke-static {v0, v1, p1, p2}, Landroidx/savedstate/n;->x(Landroid/os/Bundle;Ljava/lang/String;J)V

    .line 13
    return-void
.end method
