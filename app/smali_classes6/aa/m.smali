.class public final Laa/m;
.super Ljava/lang/Object;
.source "KidImageDetectDataEntity.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nKidImageDetectDataEntity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KidImageDetectDataEntity.kt\ncom/sand/airdroidkid/database/room/entity/KidImageDetectDataEntityKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,66:1\n1563#2:67\n1634#2,3:68\n*S KotlinDebug\n*F\n+ 1 KidImageDetectDataEntity.kt\ncom/sand/airdroidkid/database/room/entity/KidImageDetectDataEntityKt\n*L\n41#1:67\n41#1:68,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u001d\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0000*\u0008\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "",
        "Laa/l;",
        "Lcom/sand/airdroidkids/requests/response/b$a;",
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
        "SMAP\nKidImageDetectDataEntity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KidImageDetectDataEntity.kt\ncom/sand/airdroidkid/database/room/entity/KidImageDetectDataEntityKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,66:1\n1563#2:67\n1634#2,3:68\n*S KotlinDebug\n*F\n+ 1 KidImageDetectDataEntity.kt\ncom/sand/airdroidkid/database/room/entity/KidImageDetectDataEntityKt\n*L\n41#1:67\n41#1:68,3\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Ljava/util/List;)Ljava/util/List;
    .locals 19
    .param p0    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Laa/l;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/sand/airdroidkids/requests/response/b$a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    const-string v1, "<this>"

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    check-cast v0, Ljava/lang/Iterable;

    .line 10
    new-instance v1, Ljava/util/ArrayList;

    .line 12
    const/16 v2, 0xa

    .line 14
    invoke-static {v0, v2}, Lkotlin/collections/CollectionsKt;->d0(Ljava/lang/Iterable;I)I

    .line 17
    move-result v2

    .line 18
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 21
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 24
    move-result-object v0

    .line 25
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_0

    .line 31
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Laa/l;

    .line 37
    new-instance v3, Lcom/sand/airdroidkids/requests/response/b$b;

    .line 39
    new-instance v4, Lcom/sand/airdroidkid/common/requests/base/EncryptImageInfo;

    .line 41
    invoke-virtual {v2}, Laa/l;->y()I

    .line 44
    move-result v5

    .line 45
    invoke-virtual {v2}, Laa/l;->x()Ljava/lang/String;

    .line 48
    move-result-object v6

    .line 49
    invoke-virtual {v2}, Laa/l;->w()Ljava/lang/String;

    .line 52
    move-result-object v7

    .line 53
    invoke-virtual {v2}, Laa/l;->B()J

    .line 56
    move-result-wide v8

    .line 57
    invoke-virtual {v2}, Laa/l;->z()J

    .line 60
    move-result-wide v10

    .line 61
    invoke-virtual {v2}, Laa/l;->C()I

    .line 64
    move-result v12

    .line 65
    int-to-long v12, v12

    .line 66
    invoke-virtual {v2}, Laa/l;->A()I

    .line 69
    move-result v14

    .line 70
    int-to-long v14, v14

    .line 71
    invoke-direct/range {v4 .. v15}, Lcom/sand/airdroidkid/common/requests/base/EncryptImageInfo;-><init>(ILjava/lang/String;Ljava/lang/String;JJJJ)V

    .line 74
    new-instance v5, Lcom/sand/airdroidkid/common/requests/base/EncryptImageInfo;

    .line 76
    invoke-virtual {v2}, Laa/l;->G()I

    .line 79
    move-result v6

    .line 80
    invoke-virtual {v2}, Laa/l;->F()Ljava/lang/String;

    .line 83
    move-result-object v7

    .line 84
    invoke-virtual {v2}, Laa/l;->E()Ljava/lang/String;

    .line 87
    move-result-object v8

    .line 88
    invoke-virtual {v2}, Laa/l;->J()J

    .line 91
    move-result-wide v9

    .line 92
    invoke-virtual {v2}, Laa/l;->H()J

    .line 95
    move-result-wide v11

    .line 96
    invoke-virtual {v2}, Laa/l;->K()I

    .line 99
    move-result v13

    .line 100
    int-to-long v13, v13

    .line 101
    invoke-virtual {v2}, Laa/l;->I()I

    .line 104
    move-result v15

    .line 105
    move-object/from16 p0, v5

    .line 107
    move/from16 v16, v6

    .line 109
    int-to-long v5, v15

    .line 110
    move-wide/from16 v17, v5

    .line 112
    move/from16 v6, v16

    .line 114
    move-wide/from16 v15, v17

    .line 116
    move-object/from16 v5, p0

    .line 118
    invoke-direct/range {v5 .. v16}, Lcom/sand/airdroidkid/common/requests/base/EncryptImageInfo;-><init>(ILjava/lang/String;Ljava/lang/String;JJJJ)V

    .line 121
    invoke-direct {v3, v4, v5}, Lcom/sand/airdroidkids/requests/response/b$b;-><init>(Lcom/sand/airdroidkid/common/requests/base/EncryptImageInfo;Lcom/sand/airdroidkid/common/requests/base/EncryptImageInfo;)V

    .line 124
    invoke-virtual {v2}, Laa/l;->L()J

    .line 127
    move-result-wide v4

    .line 128
    invoke-virtual {v2}, Laa/l;->D()F

    .line 131
    move-result v2

    .line 132
    new-instance v6, Lcom/sand/airdroidkids/requests/response/b$a;

    .line 134
    invoke-direct {v6, v2, v3, v4, v5}, Lcom/sand/airdroidkids/requests/response/b$a;-><init>(FLcom/sand/airdroidkids/requests/response/b$b;J)V

    .line 137
    invoke-interface {v1, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 140
    goto :goto_0

    .line 141
    :cond_0
    return-object v1
.end method
