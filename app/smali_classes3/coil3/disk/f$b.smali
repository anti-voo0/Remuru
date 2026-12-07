.class final Lcoil3/disk/f$b;
.super Ljava/lang/Object;
.source "RealDiskCache.kt"

# interfaces
.implements Lcoil3/disk/a$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcoil3/disk/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRealDiskCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealDiskCache.kt\ncoil3/disk/RealDiskCache$RealEditor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\r\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\r\u0010\tR\u0018\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00108VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0014\u0010\u0012\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcoil3/disk/f$b;",
        "Lcoil3/disk/a$b;",
        "Lcoil3/disk/d$b;",
        "Lcoil3/disk/d;",
        "editor",
        "<init>",
        "(Lcoil3/disk/d$b;)V",
        "",
        "commit",
        "()V",
        "Lcoil3/disk/f$c;",
        "b",
        "()Lcoil3/disk/f$c;",
        "abort",
        "a",
        "Lcoil3/disk/d$b;",
        "Lokio/s0;",
        "getMetadata",
        "()Lokio/s0;",
        "metadata",
        "getData",
        "data",
        "coil-core_release"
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
        "SMAP\nRealDiskCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealDiskCache.kt\ncoil3/disk/RealDiskCache$RealEditor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Lcoil3/disk/d$b;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcoil3/disk/d$b;)V
    .locals 0
    .param p1    # Lcoil3/disk/d$b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcoil3/disk/f$b;->a:Lcoil3/disk/d$b;

    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic a()Lcoil3/disk/a$c;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcoil3/disk/f$b;->b()Lcoil3/disk/f$c;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public abort()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/disk/f$b;->a:Lcoil3/disk/d$b;

    .line 3
    invoke-virtual {v0}, Lcoil3/disk/d$b;->a()V

    .line 6
    return-void
.end method

.method public b()Lcoil3/disk/f$c;
    .locals 2
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/disk/f$b;->a:Lcoil3/disk/d$b;

    .line 3
    invoke-virtual {v0}, Lcoil3/disk/d$b;->c()Lcoil3/disk/d$d;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    new-instance v1, Lcoil3/disk/f$c;

    .line 11
    invoke-direct {v1, v0}, Lcoil3/disk/f$c;-><init>(Lcoil3/disk/d$d;)V

    .line 14
    return-object v1

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return-object v0
.end method

.method public commit()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/disk/f$b;->a:Lcoil3/disk/d$b;

    .line 3
    invoke-virtual {v0}, Lcoil3/disk/d$b;->b()V

    .line 6
    return-void
.end method

.method public getData()Lokio/s0;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/disk/f$b;->a:Lcoil3/disk/d$b;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lcoil3/disk/d$b;->f(I)Lokio/s0;

    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method

.method public getMetadata()Lokio/s0;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcoil3/disk/f$b;->a:Lcoil3/disk/d$b;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lcoil3/disk/d$b;->f(I)Lokio/s0;

    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method
