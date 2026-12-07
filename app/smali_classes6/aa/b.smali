.class public final Laa/b;
.super Ljava/lang/Object;
.source "ActivityContentDetectDbEntity.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0001\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Laa/a;",
        "Lcom/sand/airdroidkids/detect/model/f;",
        "b",
        "(Laa/a;)Lcom/sand/airdroidkids/detect/model/f;",
        "a",
        "(Lcom/sand/airdroidkids/detect/model/f;)Laa/a;",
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


# direct methods
.method public static final a(Lcom/sand/airdroidkids/detect/model/f;)Laa/a;
    .locals 12
    .param p0    # Lcom/sand/airdroidkids/detect/model/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v1, Laa/a;

    .line 8
    invoke-virtual {p0}, Lcom/sand/airdroidkids/detect/model/f;->m()Ljava/lang/String;

    .line 11
    move-result-object v3

    .line 12
    invoke-virtual {p0}, Lcom/sand/airdroidkids/detect/model/f;->n()I

    .line 15
    move-result v4

    .line 16
    invoke-virtual {p0}, Lcom/sand/airdroidkids/detect/model/f;->j()Ljava/lang/String;

    .line 19
    move-result-object v5

    .line 20
    invoke-virtual {p0}, Lcom/sand/airdroidkids/detect/model/f;->k()Ljava/lang/String;

    .line 23
    move-result-object v6

    .line 24
    invoke-virtual {p0}, Lcom/sand/airdroidkids/detect/model/f;->o()Ljava/lang/String;

    .line 27
    move-result-object v7

    .line 28
    invoke-virtual {p0}, Lcom/sand/airdroidkids/detect/model/f;->p()J

    .line 31
    move-result-wide v8

    .line 32
    const/4 v10, 0x1

    .line 33
    const/4 v11, 0x0

    .line 34
    const/4 v2, 0x0

    .line 35
    invoke-direct/range {v1 .. v11}, Laa/a;-><init>(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 38
    return-object v1
.end method

.method public static final b(Laa/a;)Lcom/sand/airdroidkids/detect/model/f;
    .locals 10
    .param p0    # Laa/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0}, Laa/a;->l()I

    .line 9
    move-result v0

    .line 10
    invoke-virtual {p0}, Laa/a;->m()Ljava/lang/String;

    .line 13
    move-result-object v5

    .line 14
    invoke-virtual {p0}, Laa/a;->n()I

    .line 17
    move-result v6

    .line 18
    invoke-virtual {p0}, Laa/a;->j()Ljava/lang/String;

    .line 21
    move-result-object v7

    .line 22
    invoke-virtual {p0}, Laa/a;->k()Ljava/lang/String;

    .line 25
    move-result-object v9

    .line 26
    invoke-virtual {p0}, Laa/a;->o()Ljava/lang/String;

    .line 29
    move-result-object v8

    .line 30
    invoke-virtual {p0}, Laa/a;->p()J

    .line 33
    move-result-wide v3

    .line 34
    new-instance v1, Lcom/sand/airdroidkids/detect/model/f;

    .line 36
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    move-result-object v2

    .line 40
    invoke-direct/range {v1 .. v9}, Lcom/sand/airdroidkids/detect/model/f;-><init>(Ljava/lang/Integer;JLjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    return-object v1
.end method
