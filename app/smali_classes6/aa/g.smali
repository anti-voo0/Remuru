.class public final Laa/g;
.super Ljava/lang/Object;
.source "KidBrowserHistoryEntity.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nKidBrowserHistoryEntity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KidBrowserHistoryEntity.kt\ncom/sand/airdroidkid/database/room/entity/KidBrowserHistoryEntityKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,55:1\n1563#2:56\n1634#2,3:57\n*S KotlinDebug\n*F\n+ 1 KidBrowserHistoryEntity.kt\ncom/sand/airdroidkid/database/room/entity/KidBrowserHistoryEntityKt\n*L\n41#1:56\n41#1:57,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u001d\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0000*\u0008\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "",
        "Laa/f;",
        "Lcom/sand/airdroidkids/requests/response/l$b;",
        "a",
        "(Ljava/util/List;)Ljava/util/List;",
        "AirDroid_Kids_1.8.7.0_intlRelease"
    }
    k = 0x2
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nKidBrowserHistoryEntity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KidBrowserHistoryEntity.kt\ncom/sand/airdroidkid/database/room/entity/KidBrowserHistoryEntityKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,55:1\n1563#2:56\n1634#2,3:57\n*S KotlinDebug\n*F\n+ 1 KidBrowserHistoryEntity.kt\ncom/sand/airdroidkid/database/room/entity/KidBrowserHistoryEntityKt\n*L\n41#1:56\n41#1:57,3\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Ljava/util/List;)Ljava/util/List;
    .locals 14
    .param p0    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Laa/f;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/sand/airdroidkids/requests/response/l$b;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    check-cast p0, Ljava/lang/Iterable;

    .line 8
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    const/16 v1, 0xa

    .line 12
    invoke-static {p0, v1}, Lkotlin/collections/CollectionsKt;->d0(Ljava/lang/Iterable;I)I

    .line 15
    move-result v1

    .line 16
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 19
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 22
    move-result-object p0

    .line 23
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 29
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Laa/f;

    .line 35
    new-instance v2, Lcom/sand/airdroidkids/requests/response/l$b;

    .line 37
    invoke-virtual {v1}, Laa/f;->x()Ljava/lang/String;

    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v1}, Laa/f;->t()Ljava/lang/String;

    .line 44
    move-result-object v4

    .line 45
    invoke-virtual {v1}, Laa/f;->s()Ljava/lang/String;

    .line 48
    move-result-object v5

    .line 49
    invoke-virtual {v1}, Laa/f;->w()Ljava/lang/String;

    .line 52
    move-result-object v6

    .line 53
    invoke-virtual {v1}, Laa/f;->v()I

    .line 56
    move-result v7

    .line 57
    invoke-virtual {v1}, Laa/f;->q()Ljava/lang/String;

    .line 60
    move-result-object v8

    .line 61
    invoke-virtual {v1}, Laa/f;->r()Ljava/lang/String;

    .line 64
    move-result-object v9

    .line 65
    invoke-virtual {v1}, Laa/f;->o()Ljava/lang/String;

    .line 68
    move-result-object v10

    .line 69
    invoke-virtual {v1}, Laa/f;->p()Ljava/lang/String;

    .line 72
    move-result-object v11

    .line 73
    invoke-virtual {v1}, Laa/f;->n()J

    .line 76
    move-result-wide v12

    .line 77
    invoke-direct/range {v2 .. v13}, Lcom/sand/airdroidkids/requests/response/l$b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 80
    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 83
    goto :goto_0

    .line 84
    :cond_0
    return-object v0
.end method
