.class public final Lcoil3/disk/d$e;
.super Lokio/w;
.source "DiskLruCache.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcoil3/disk/d;-><init>(Lokio/v;Lokio/s0;Lkotlinx/coroutines/m0;JII)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDiskLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiskLruCache.kt\ncoil3/disk/DiskLruCache$fileSystem$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,860:1\n1#2:861\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "coil3/disk/d$e",
        "Lokio/w;",
        "Lokio/s0;",
        "file",
        "",
        "mustCreate",
        "Lokio/a1;",
        "K",
        "(Lokio/s0;Z)Lokio/a1;",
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
        "SMAP\nDiskLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiskLruCache.kt\ncoil3/disk/DiskLruCache$fileSystem$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,860:1\n1#2:861\n*E\n"
    }
.end annotation


# direct methods
.method constructor <init>(Lokio/v;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lokio/w;-><init>(Lokio/v;)V

    .line 4
    return-void
.end method


# virtual methods
.method public K(Lokio/s0;Z)Lokio/a1;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Lokio/s0;->q()Lokio/s0;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0, v0}, Lokio/v;->j(Lokio/s0;)V

    .line 10
    :cond_0
    invoke-super {p0, p1, p2}, Lokio/w;->K(Lokio/s0;Z)Lokio/a1;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method
