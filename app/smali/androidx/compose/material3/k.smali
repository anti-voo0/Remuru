.class public final Landroidx/compose/material3/k;
.super Ljava/lang/Object;
.source "TimePicker.kt"

# interfaces
.implements Landroidx/compose/material3/i80;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/AnalogTimePickerState\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,2144:1\n113#2:2145\n85#3:2146\n117#3,2:2147\n604#4,7:2149\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/AnalogTimePickerState\n*L\n735#1:2145\n735#1:2146\n735#1:2147,2\n842#1:2149,7\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u000e\u0008\u0002\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\u0008\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\u000c\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\n*\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\rJ\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u0012*\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\rJ\u001e\u0010\u001a\u001a\u00020\u000e2\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0018H\u0086@\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u001e\u0010\u001c\u001a\u00020\u000e2\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0018H\u0086@\u00a2\u0006\u0004\u0008\u001c\u0010\u001bJ0\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\n2\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00182\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u0004H\u0086@\u00a2\u0006\u0004\u0008\u001e\u0010\u001fR\u0017\u0010\u0002\u001a\u00020\u00018\u0006\u00a2\u0006\u000c\n\u0004\u0008 \u0010!\u001a\u0004\u0008\"\u0010#R\u001d\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008$\u0010%\u001a\u0004\u0008&\u0010\'R+\u00100\u001a\u00020(2\u0006\u0010)\u001a\u00020(8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008*\u0010+\u001a\u0004\u0008,\u0010-\"\u0004\u0008.\u0010/R\u0016\u00102\u001a\u00020\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00081\u0010\u0013R\u0016\u00104\u001a\u00020\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00083\u0010\u0013R\"\u00109\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u000206058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00087\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008;\u0010<R\u0011\u0010?\u001a\u00020\n8F\u00a2\u0006\u0006\u001a\u0004\u0008>\u0010-R\u0011\u0010C\u001a\u00020@8F\u00a2\u0006\u0006\u001a\u0004\u0008A\u0010BR$\u0010G\u001a\u00020\u00122\u0006\u0010D\u001a\u00020\u00128V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008*\u0010E\"\u0004\u0008;\u0010FR$\u0010H\u001a\u00020\u00122\u0006\u0010D\u001a\u00020\u00128V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008$\u0010E\"\u0004\u00087\u0010FR\u001c\u0010L\u001a\u00020\u00048\u0016@\u0016X\u0096\u000f\u00a2\u0006\u000c\u001a\u0004\u0008I\u0010\t\"\u0004\u0008J\u0010KR\u001c\u0010N\u001a\u00020M8\u0016@\u0016X\u0096\u000f\u00a2\u0006\u000c\u001a\u0004\u00083\u0010E\"\u0004\u00081\u0010F\u00a8\u0006O"
    }
    d2 = {
        "Landroidx/compose/material3/k;",
        "Landroidx/compose/material3/i80;",
        "state",
        "Landroidx/compose/ui/node/h2;",
        "",
        "userOverride",
        "<init>",
        "(Landroidx/compose/material3/i80;Landroidx/compose/ui/node/h2;)V",
        "y",
        "()Z",
        "",
        "new",
        "s",
        "(F)F",
        "",
        "H",
        "()V",
        "z",
        "",
        "F",
        "(F)I",
        "G",
        "angle",
        "A",
        "Landroidx/compose/animation/core/n;",
        "animationSpec",
        "r",
        "(Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "B",
        "animate",
        "C",
        "(FLandroidx/compose/animation/core/n;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "a",
        "Landroidx/compose/material3/i80;",
        "w",
        "()Landroidx/compose/material3/i80;",
        "b",
        "Landroidx/compose/ui/node/h2;",
        "x",
        "()Landroidx/compose/ui/node/h2;",
        "Landroidx/compose/ui/unit/i;",
        "<set-?>",
        "c",
        "Landroidx/compose/runtime/e5;",
        "v",
        "()F",
        "E",
        "(F)V",
        "currentDiameter",
        "d",
        "hourAngle",
        "e",
        "minuteAngle",
        "Landroidx/compose/animation/core/c;",
        "Landroidx/compose/animation/core/r;",
        "f",
        "Landroidx/compose/animation/core/c;",
        "anim",
        "Landroidx/compose/foundation/a5;",
        "g",
        "Landroidx/compose/foundation/a5;",
        "mutex",
        "u",
        "currentAngle",
        "Landroidx/collection/m0;",
        "t",
        "()Landroidx/collection/m0;",
        "clockFaceValues",
        "value",
        "()I",
        "(I)V",
        "minute",
        "hour",
        "h",
        "i",
        "(Z)V",
        "is24hour",
        "Landroidx/compose/material3/h80;",
        "selection",
        "material3"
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
        "SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/AnalogTimePickerState\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,2144:1\n113#2:2145\n85#3:2146\n117#3,2:2147\n604#4,7:2149\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/AnalogTimePickerState\n*L\n735#1:2145\n735#1:2146\n735#1:2147,2\n842#1:2149,7\n*E\n"
    }
.end annotation


# static fields
.field public static final h:I = 0x8


# instance fields
.field private final a:Landroidx/compose/material3/i80;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/ui/node/h2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/ui/node/h2<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:F

.field private e:F

.field private f:Landroidx/compose/animation/core/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/c<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/r;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Landroidx/compose/foundation/a5;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/material3/i80;Landroidx/compose/ui/node/h2;)V
    .locals 3
    .param p1    # Landroidx/compose/material3/i80;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/node/h2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/i80;",
            "Landroidx/compose/ui/node/h2<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/compose/material3/k;->a:Landroidx/compose/material3/i80;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/k;->b:Landroidx/compose/ui/node/h2;

    const/4 p2, 0x0

    int-to-float p2, p2

    .line 4
    invoke-static {p2}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    move-result-object p2

    const/4 v0, 0x0

    const/4 v1, 0x2

    .line 5
    invoke-static {p2, v0, v1, v0}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p2

    iput-object p2, p0, Landroidx/compose/material3/k;->c:Landroidx/compose/runtime/e5;

    .line 6
    invoke-interface {p1}, Landroidx/compose/material3/i80;->b()I

    move-result p2

    rem-int/lit8 p2, p2, 0xc

    int-to-float p2, p2

    const v2, 0x3f060a92

    mul-float/2addr p2, v2

    const v2, 0x3fc90fdb

    sub-float/2addr p2, v2

    iput p2, p0, Landroidx/compose/material3/k;->d:F

    .line 7
    invoke-interface {p1}, Landroidx/compose/material3/i80;->c()I

    move-result p1

    int-to-float p1, p1

    const p2, 0x3dd67750

    mul-float/2addr p1, p2

    sub-float/2addr p1, v2

    iput p1, p0, Landroidx/compose/material3/k;->e:F

    .line 8
    iget p1, p0, Landroidx/compose/material3/k;->d:F

    const/4 p2, 0x0

    invoke-static {p1, p2, v1, v0}, Landroidx/compose/animation/core/d;->b(FFILjava/lang/Object;)Landroidx/compose/animation/core/c;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material3/k;->f:Landroidx/compose/animation/core/c;

    .line 9
    new-instance p1, Landroidx/compose/foundation/a5;

    invoke-direct {p1}, Landroidx/compose/foundation/a5;-><init>()V

    iput-object p1, p0, Landroidx/compose/material3/k;->g:Landroidx/compose/foundation/a5;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/material3/i80;Landroidx/compose/ui/node/h2;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    .line 10
    new-instance p2, Landroidx/compose/ui/node/h2;

    invoke-direct {p2}, Landroidx/compose/ui/node/h2;-><init>()V

    .line 11
    :cond_0
    invoke-direct {p0, p1, p2}, Landroidx/compose/material3/k;-><init>(Landroidx/compose/material3/i80;Landroidx/compose/ui/node/h2;)V

    return-void
.end method

.method private final A(F)F
    .locals 1

    .prologue
    .line 1
    const v0, 0x3fc90fdb

    .line 4
    add-float/2addr p1, v0

    .line 5
    const/4 v0, 0x0

    .line 6
    cmpg-float v0, p1, v0

    .line 8
    if-gez v0, :cond_0

    .line 10
    const v0, 0x40c90fdb

    .line 13
    add-float/2addr p1, v0

    .line 14
    :cond_0
    return p1
.end method

.method public static synthetic D(Landroidx/compose/material3/k;FLandroidx/compose/animation/core/n;ZLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p5, 0x4

    .line 3
    if-eqz p5, :cond_0

    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/compose/material3/k;->C(FLandroidx/compose/animation/core/n;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private final F(F)I
    .locals 4

    .prologue
    .line 1
    const v0, 0x3e860a92

    .line 4
    float-to-double v0, v0

    .line 5
    const-wide v2, 0x3ff921fb54442d18L    # 1.5707963267948966

    .line 10
    add-double/2addr v0, v2

    .line 11
    float-to-double v2, p1

    .line 12
    add-double/2addr v2, v0

    .line 13
    const p1, 0x3f060a92

    .line 16
    float-to-double v0, p1

    .line 17
    div-double/2addr v2, v0

    .line 18
    double-to-int p1, v2

    .line 19
    rem-int/lit8 p1, p1, 0xc

    .line 21
    return p1
.end method

.method private final G(F)I
    .locals 4

    .prologue
    .line 1
    const v0, 0x3d567750

    .line 4
    float-to-double v0, v0

    .line 5
    const-wide v2, 0x3ff921fb54442d18L    # 1.5707963267948966

    .line 10
    add-double/2addr v0, v2

    .line 11
    float-to-double v2, p1

    .line 12
    add-double/2addr v2, v0

    .line 13
    const p1, 0x3dd67750

    .line 16
    float-to-double v0, p1

    .line 17
    div-double/2addr v2, v0

    .line 18
    double-to-int p1, v2

    .line 19
    rem-int/lit8 p1, p1, 0x3c

    .line 21
    return p1
.end method

.method private final H()V
    .locals 6

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/snapshots/m;->e:Landroidx/compose/runtime/snapshots/m$a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/m$a;->g()Landroidx/compose/runtime/snapshots/m;

    .line 6
    move-result-object v1

    .line 7
    if-eqz v1, :cond_0

    .line 9
    invoke-virtual {v1}, Landroidx/compose/runtime/snapshots/m;->l()Lkotlin/jvm/functions/Function1;

    .line 12
    move-result-object v2

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v2, 0x0

    .line 15
    :goto_0
    invoke-virtual {v0, v1}, Landroidx/compose/runtime/snapshots/m$a;->m(Landroidx/compose/runtime/snapshots/m;)Landroidx/compose/runtime/snapshots/m;

    .line 18
    move-result-object v3

    .line 19
    :try_start_0
    iget-object v4, p0, Landroidx/compose/material3/k;->a:Landroidx/compose/material3/i80;

    .line 21
    invoke-interface {v4}, Landroidx/compose/material3/i80;->c()I

    .line 24
    move-result v5

    .line 25
    invoke-interface {v4, v5}, Landroidx/compose/material3/i80;->g(I)V

    .line 28
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    invoke-virtual {v0, v1, v3, v2}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 33
    return-void

    .line 34
    :catchall_0
    move-exception v4

    .line 35
    invoke-virtual {v0, v1, v3, v2}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 38
    throw v4
.end method

.method public static final synthetic a(Landroidx/compose/material3/k;F)F
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/material3/k;->s(F)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic j(Landroidx/compose/material3/k;)Landroidx/compose/animation/core/c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/material3/k;->f:Landroidx/compose/animation/core/c;

    .line 3
    return-object p0
.end method

.method public static final synthetic k(Landroidx/compose/material3/k;)F
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/compose/material3/k;->d:F

    .line 3
    return p0
.end method

.method public static final synthetic l(Landroidx/compose/material3/k;)F
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/compose/material3/k;->e:F

    .line 3
    return p0
.end method

.method public static final synthetic m(Landroidx/compose/material3/k;F)F
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/material3/k;->A(F)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic n(Landroidx/compose/material3/k;F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/material3/k;->d:F

    .line 3
    return-void
.end method

.method public static final synthetic o(Landroidx/compose/material3/k;F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/material3/k;->e:F

    .line 3
    return-void
.end method

.method public static final synthetic p(Landroidx/compose/material3/k;F)I
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/material3/k;->F(F)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic q(Landroidx/compose/material3/k;F)I
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/material3/k;->G(F)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final s(F)F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/k;->f:Landroidx/compose/animation/core/c;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Number;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 12
    move-result v0

    .line 13
    sub-float/2addr v0, p1

    .line 14
    :goto_0
    const p1, 0x40490fdb    # (float)Math.PI

    .line 17
    cmpl-float p1, v0, p1

    .line 19
    const v1, 0x40c90fdb

    .line 22
    if-lez p1, :cond_0

    .line 24
    sub-float/2addr v0, v1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    :goto_1
    const p1, -0x3fb6f025

    .line 29
    cmpg-float p1, v0, p1

    .line 31
    if-gtz p1, :cond_1

    .line 33
    add-float/2addr v0, v1

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    iget-object p1, p0, Landroidx/compose/material3/k;->f:Landroidx/compose/animation/core/c;

    .line 37
    invoke-virtual {p1}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Ljava/lang/Number;

    .line 43
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 46
    move-result p1

    .line 47
    sub-float/2addr p1, v0

    .line 48
    return p1
.end method

.method private final y()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/k;->a:Landroidx/compose/material3/i80;

    .line 3
    invoke-interface {v0}, Landroidx/compose/material3/i80;->e()I

    .line 6
    move-result v0

    .line 7
    sget-object v1, Landroidx/compose/material3/h80;->b:Landroidx/compose/material3/h80$a;

    .line 9
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Landroidx/compose/material3/h80;->a()I

    .line 15
    move-result v1

    .line 16
    if-ne v0, v1, :cond_0

    .line 18
    iget-object v0, p0, Landroidx/compose/material3/k;->f:Landroidx/compose/animation/core/c;

    .line 20
    invoke-virtual {v0}, Landroidx/compose/animation/core/c;->s()Ljava/lang/Object;

    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Ljava/lang/Number;

    .line 26
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 29
    move-result v0

    .line 30
    invoke-direct {p0, v0}, Landroidx/compose/material3/k;->z(F)F

    .line 33
    move-result v0

    .line 34
    iget v1, p0, Landroidx/compose/material3/k;->d:F

    .line 36
    invoke-direct {p0, v1}, Landroidx/compose/material3/k;->z(F)F

    .line 39
    move-result v1

    .line 40
    cmpg-float v0, v0, v1

    .line 42
    if-nez v0, :cond_0

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    iget-object v0, p0, Landroidx/compose/material3/k;->a:Landroidx/compose/material3/i80;

    .line 47
    invoke-interface {v0}, Landroidx/compose/material3/i80;->e()I

    .line 50
    move-result v0

    .line 51
    invoke-static {}, Landroidx/compose/material3/h80;->b()I

    .line 54
    move-result v1

    .line 55
    if-ne v0, v1, :cond_1

    .line 57
    iget-object v0, p0, Landroidx/compose/material3/k;->f:Landroidx/compose/animation/core/c;

    .line 59
    invoke-virtual {v0}, Landroidx/compose/animation/core/c;->s()Ljava/lang/Object;

    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Ljava/lang/Number;

    .line 65
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 68
    move-result v0

    .line 69
    invoke-direct {p0, v0}, Landroidx/compose/material3/k;->z(F)F

    .line 72
    move-result v0

    .line 73
    iget v1, p0, Landroidx/compose/material3/k;->e:F

    .line 75
    invoke-direct {p0, v1}, Landroidx/compose/material3/k;->z(F)F

    .line 78
    move-result v1

    .line 79
    cmpg-float v0, v0, v1

    .line 81
    if-nez v0, :cond_1

    .line 83
    :goto_0
    const/4 v0, 0x0

    .line 84
    return v0

    .line 85
    :cond_1
    const/4 v0, 0x1

    .line 86
    return v0
.end method

.method private final z(F)F
    .locals 6

    .prologue
    .line 1
    float-to-double v0, p1

    .line 2
    const-wide v2, 0x401921fb54442d18L    # 6.283185307179586

    .line 7
    rem-double/2addr v0, v2

    .line 8
    const-wide/16 v4, 0x0

    .line 10
    cmpg-double p1, v0, v4

    .line 12
    if-gez p1, :cond_0

    .line 14
    add-double/2addr v0, v2

    .line 15
    :cond_0
    double-to-float p1, v0

    .line 16
    return p1
.end method


# virtual methods
.method public final B(Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .param p1    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/k;->a:Landroidx/compose/material3/i80;

    .line 3
    invoke-interface {v0}, Landroidx/compose/material3/i80;->e()I

    .line 6
    move-result v0

    .line 7
    sget-object v1, Landroidx/compose/material3/h80;->b:Landroidx/compose/material3/h80$a;

    .line 9
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Landroidx/compose/material3/h80;->a()I

    .line 15
    move-result v1

    .line 16
    if-ne v0, v1, :cond_0

    .line 18
    iget v0, p0, Landroidx/compose/material3/k;->d:F

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget v0, p0, Landroidx/compose/material3/k;->e:F

    .line 23
    :goto_0
    invoke-direct {p0, v0}, Landroidx/compose/material3/k;->s(F)F

    .line 26
    move-result v0

    .line 27
    iget-object v1, p0, Landroidx/compose/material3/k;->g:Landroidx/compose/foundation/a5;

    .line 29
    sget-object v2, Landroidx/compose/foundation/z4;->PreventUserInput:Landroidx/compose/foundation/z4;

    .line 31
    new-instance v3, Landroidx/compose/material3/k$b;

    .line 33
    const/4 v4, 0x0

    .line 34
    invoke-direct {v3, p0, v0, p1, v4}, Landroidx/compose/material3/k$b;-><init>(Landroidx/compose/material3/k;FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)V

    .line 37
    invoke-virtual {v1, v2, v3, p2}, Landroidx/compose/foundation/a5;->d(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 40
    move-result-object p1

    .line 41
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 43
    if-ne p1, p2, :cond_1

    .line 45
    return-object p1

    .line 46
    :cond_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 48
    return-object p1
.end method

.method public final C(FLandroidx/compose/animation/core/n;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .param p2    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/k;->b:Landroidx/compose/ui/node/h2;

    .line 3
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/compose/ui/node/h2;->b(Ljava/lang/Object;)V

    .line 8
    iget-object v0, p0, Landroidx/compose/material3/k;->g:Landroidx/compose/foundation/a5;

    .line 10
    sget-object v1, Landroidx/compose/foundation/z4;->UserInput:Landroidx/compose/foundation/z4;

    .line 12
    new-instance v2, Landroidx/compose/material3/k$c;

    .line 14
    const/4 v7, 0x0

    .line 15
    move-object v3, p0

    .line 16
    move v4, p1

    .line 17
    move-object v6, p2

    .line 18
    move v5, p3

    .line 19
    invoke-direct/range {v2 .. v7}, Landroidx/compose/material3/k$c;-><init>(Landroidx/compose/material3/k;FZLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)V

    .line 22
    invoke-virtual {v0, v1, v2, p4}, Landroidx/compose/foundation/a5;->d(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 25
    move-result-object p1

    .line 26
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 28
    if-ne p1, p2, :cond_0

    .line 30
    return-object p1

    .line 31
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    return-object p1
.end method

.method public final E(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/k;->c:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public b()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/k;->a:Landroidx/compose/material3/i80;

    .line 3
    invoke-interface {v0}, Landroidx/compose/material3/i80;->b()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public c()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/k;->a:Landroidx/compose/material3/i80;

    .line 3
    invoke-interface {v0}, Landroidx/compose/material3/i80;->c()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public d(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/k;->a:Landroidx/compose/material3/i80;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/material3/i80;->d(I)V

    .line 6
    return-void
.end method

.method public e()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/k;->a:Landroidx/compose/material3/i80;

    .line 3
    invoke-interface {v0}, Landroidx/compose/material3/i80;->e()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public f(I)V
    .locals 3

    .prologue
    .line 1
    rem-int/lit8 v0, p1, 0xc

    .line 3
    int-to-float v0, v0

    .line 4
    const v1, 0x3f060a92

    .line 7
    mul-float/2addr v0, v1

    .line 8
    const v1, 0x3fc90fdb

    .line 11
    sub-float/2addr v0, v1

    .line 12
    iput v0, p0, Landroidx/compose/material3/k;->d:F

    .line 14
    iget-object v0, p0, Landroidx/compose/material3/k;->a:Landroidx/compose/material3/i80;

    .line 16
    invoke-interface {v0, p1}, Landroidx/compose/material3/i80;->f(I)V

    .line 19
    iget-object p1, p0, Landroidx/compose/material3/k;->a:Landroidx/compose/material3/i80;

    .line 21
    invoke-interface {p1}, Landroidx/compose/material3/i80;->e()I

    .line 24
    move-result p1

    .line 25
    sget-object v0, Landroidx/compose/material3/h80;->b:Landroidx/compose/material3/h80$a;

    .line 27
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    invoke-static {}, Landroidx/compose/material3/h80;->a()I

    .line 33
    move-result v0

    .line 34
    if-ne p1, v0, :cond_0

    .line 36
    iget p1, p0, Landroidx/compose/material3/k;->d:F

    .line 38
    const/4 v0, 0x2

    .line 39
    const/4 v1, 0x0

    .line 40
    const/4 v2, 0x0

    .line 41
    invoke-static {p1, v2, v0, v1}, Landroidx/compose/animation/core/d;->b(FFILjava/lang/Object;)Landroidx/compose/animation/core/c;

    .line 44
    move-result-object p1

    .line 45
    iput-object p1, p0, Landroidx/compose/material3/k;->f:Landroidx/compose/animation/core/c;

    .line 47
    :cond_0
    return-void
.end method

.method public g(I)V
    .locals 3

    .prologue
    .line 1
    const v0, 0x3dd67750

    .line 4
    int-to-float v1, p1

    .line 5
    mul-float/2addr v1, v0

    .line 6
    const v0, 0x3fc90fdb

    .line 9
    sub-float/2addr v1, v0

    .line 10
    iput v1, p0, Landroidx/compose/material3/k;->e:F

    .line 12
    iget-object v0, p0, Landroidx/compose/material3/k;->a:Landroidx/compose/material3/i80;

    .line 14
    invoke-interface {v0, p1}, Landroidx/compose/material3/i80;->g(I)V

    .line 17
    iget-object p1, p0, Landroidx/compose/material3/k;->a:Landroidx/compose/material3/i80;

    .line 19
    invoke-interface {p1}, Landroidx/compose/material3/i80;->e()I

    .line 22
    move-result p1

    .line 23
    sget-object v0, Landroidx/compose/material3/h80;->b:Landroidx/compose/material3/h80$a;

    .line 25
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    invoke-static {}, Landroidx/compose/material3/h80;->b()I

    .line 31
    move-result v0

    .line 32
    if-ne p1, v0, :cond_0

    .line 34
    iget p1, p0, Landroidx/compose/material3/k;->e:F

    .line 36
    const/4 v0, 0x2

    .line 37
    const/4 v1, 0x0

    .line 38
    const/4 v2, 0x0

    .line 39
    invoke-static {p1, v2, v0, v1}, Landroidx/compose/animation/core/d;->b(FFILjava/lang/Object;)Landroidx/compose/animation/core/c;

    .line 42
    move-result-object p1

    .line 43
    iput-object p1, p0, Landroidx/compose/material3/k;->f:Landroidx/compose/animation/core/c;

    .line 45
    :cond_0
    invoke-direct {p0}, Landroidx/compose/material3/k;->H()V

    .line 48
    return-void
.end method

.method public h()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/k;->a:Landroidx/compose/material3/i80;

    .line 3
    invoke-interface {v0}, Landroidx/compose/material3/i80;->h()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public i(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/k;->a:Landroidx/compose/material3/i80;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/material3/i80;->i(Z)V

    .line 6
    return-void
.end method

.method public final r(Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .param p1    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/material3/k;->y()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    return-object p1

    .line 10
    :cond_0
    iget-object v0, p0, Landroidx/compose/material3/k;->a:Landroidx/compose/material3/i80;

    .line 12
    invoke-interface {v0}, Landroidx/compose/material3/i80;->e()I

    .line 15
    move-result v0

    .line 16
    sget-object v1, Landroidx/compose/material3/h80;->b:Landroidx/compose/material3/h80$a;

    .line 18
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    invoke-static {}, Landroidx/compose/material3/h80;->a()I

    .line 24
    move-result v1

    .line 25
    if-ne v0, v1, :cond_1

    .line 27
    iget v0, p0, Landroidx/compose/material3/k;->d:F

    .line 29
    invoke-direct {p0, v0}, Landroidx/compose/material3/k;->s(F)F

    .line 32
    move-result v0

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    iget v0, p0, Landroidx/compose/material3/k;->e:F

    .line 36
    invoke-direct {p0, v0}, Landroidx/compose/material3/k;->s(F)F

    .line 39
    move-result v0

    .line 40
    :goto_0
    iget-object v1, p0, Landroidx/compose/material3/k;->g:Landroidx/compose/foundation/a5;

    .line 42
    sget-object v2, Landroidx/compose/foundation/z4;->PreventUserInput:Landroidx/compose/foundation/z4;

    .line 44
    new-instance v3, Landroidx/compose/material3/k$a;

    .line 46
    const/4 v4, 0x0

    .line 47
    invoke-direct {v3, p0, v0, p1, v4}, Landroidx/compose/material3/k$a;-><init>(Landroidx/compose/material3/k;FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)V

    .line 50
    invoke-virtual {v1, v2, v3, p2}, Landroidx/compose/foundation/a5;->d(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 53
    move-result-object p1

    .line 54
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 56
    if-ne p1, p2, :cond_2

    .line 58
    return-object p1

    .line 59
    :cond_2
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 61
    return-object p1
.end method

.method public final t()Landroidx/collection/m0;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/k;->a:Landroidx/compose/material3/i80;

    .line 3
    invoke-interface {v0}, Landroidx/compose/material3/i80;->e()I

    .line 6
    move-result v0

    .line 7
    sget-object v1, Landroidx/compose/material3/h80;->b:Landroidx/compose/material3/h80$a;

    .line 9
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Landroidx/compose/material3/h80;->b()I

    .line 15
    move-result v1

    .line 16
    if-ne v0, v1, :cond_0

    .line 18
    invoke-static {}, Landroidx/compose/material3/t70;->x1()Landroidx/collection/m0;

    .line 21
    move-result-object v0

    .line 22
    return-object v0

    .line 23
    :cond_0
    invoke-static {}, Landroidx/compose/material3/t70;->u1()Landroidx/collection/m0;

    .line 26
    move-result-object v0

    .line 27
    return-object v0
.end method

.method public final u()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/k;->f:Landroidx/compose/animation/core/c;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Number;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final v()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/k;->c:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/unit/i;

    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/unit/i;->u()F

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final w()Landroidx/compose/material3/i80;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/k;->a:Landroidx/compose/material3/i80;

    .line 3
    return-object v0
.end method

.method public final x()Landroidx/compose/ui/node/h2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/ui/node/h2<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/k;->b:Landroidx/compose/ui/node/h2;

    .line 3
    return-object v0
.end method
