.class public final Laa/j;
.super Ljava/lang/Object;
.source "KidDomainCategoryMapEntity.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/sand/airdroidkids/requests/response/KidGetHotDomainsHttpData$HotDomain;",
        "Laa/i;",
        "a",
        "(Lcom/sand/airdroidkids/requests/response/KidGetHotDomainsHttpData$HotDomain;)Laa/i;",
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
.method public static final a(Lcom/sand/airdroidkids/requests/response/KidGetHotDomainsHttpData$HotDomain;)Laa/i;
    .locals 5
    .param p0    # Lcom/sand/airdroidkids/requests/response/KidGetHotDomainsHttpData$HotDomain;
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
    new-instance v0, Laa/i;

    .line 8
    invoke-virtual {p0}, Lcom/sand/airdroidkids/requests/response/KidGetHotDomainsHttpData$HotDomain;->getHash()Ljava/lang/String;

    .line 11
    move-result-object v1

    .line 12
    const-string v2, ""

    .line 14
    if-nez v1, :cond_0

    .line 16
    move-object v1, v2

    .line 17
    :cond_0
    invoke-virtual {p0}, Lcom/sand/airdroidkids/requests/response/KidGetHotDomainsHttpData$HotDomain;->getDomain()Ljava/lang/String;

    .line 20
    move-result-object v3

    .line 21
    if-nez v3, :cond_1

    .line 23
    move-object v3, v2

    .line 24
    :cond_1
    invoke-virtual {p0}, Lcom/sand/airdroidkids/requests/response/KidGetHotDomainsHttpData$HotDomain;->getCategory()Ljava/lang/String;

    .line 27
    move-result-object v4

    .line 28
    if-nez v4, :cond_2

    .line 30
    move-object v4, v2

    .line 31
    :cond_2
    invoke-virtual {p0}, Lcom/sand/airdroidkids/requests/response/KidGetHotDomainsHttpData$HotDomain;->getCategoryIn()Ljava/lang/String;

    .line 34
    move-result-object p0

    .line 35
    if-nez p0, :cond_3

    .line 37
    goto :goto_0

    .line 38
    :cond_3
    move-object v2, p0

    .line 39
    :goto_0
    invoke-direct {v0, v1, v3, v4, v2}, Laa/i;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 42
    return-object v0
.end method
