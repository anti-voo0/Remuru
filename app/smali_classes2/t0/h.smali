.class public final Lt0/h;
.super Ljava/lang/Object;
.source "VelocityTracker.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\r\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0011\u0010\u0003R\u001a\u0010\u0016\u001a\u00020\u00128\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0017"
    }
    d2 = {
        "Lt0/h;",
        "",
        "<init>",
        "()V",
        "",
        "timeMillis",
        "Lo0/g;",
        "position",
        "",
        "a",
        "(JJ)V",
        "Landroidx/compose/ui/unit/d0;",
        "b",
        "()J",
        "maximumVelocity",
        "c",
        "(J)J",
        "e",
        "Lt0/d;",
        "Lt0/d;",
        "d",
        "()Lt0/d;",
        "platformVelocityTracker",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final b:I = 0x8


# instance fields
.field private final a:Lt0/d;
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

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Lt0/b;

    .line 6
    invoke-direct {v0}, Lt0/b;-><init>()V

    .line 9
    iput-object v0, p0, Lt0/h;->a:Lt0/d;

    .line 11
    return-void
.end method


# virtual methods
.method public final a(JJ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lt0/h;->a:Lt0/d;

    .line 3
    invoke-interface {v0, p1, p2, p3, p4}, Lt0/d;->b(JJ)V

    .line 6
    return-void
.end method

.method public final b()J
    .locals 3

    .prologue
    .line 1
    const v0, 0x7f7fffff    # Float.MAX_VALUE

    .line 4
    invoke-static {v0, v0}, Landroidx/compose/ui/unit/e0;->a(FF)J

    .line 7
    move-result-wide v0

    .line 8
    iget-object v2, p0, Lt0/h;->a:Lt0/d;

    .line 10
    invoke-interface {v2, v0, v1}, Lt0/d;->a(J)J

    .line 13
    move-result-wide v0

    .line 14
    return-wide v0
.end method

.method public final c(J)J
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lt0/h;->a:Lt0/d;

    .line 3
    invoke-interface {v0, p1, p2}, Lt0/d;->a(J)J

    .line 6
    move-result-wide p1

    .line 7
    return-wide p1
.end method

.method public final d()Lt0/d;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lt0/h;->a:Lt0/d;

    .line 3
    return-object v0
.end method

.method public final e()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lt0/h;->a:Lt0/d;

    .line 3
    invoke-interface {v0}, Lt0/d;->d()V

    .line 6
    return-void
.end method
