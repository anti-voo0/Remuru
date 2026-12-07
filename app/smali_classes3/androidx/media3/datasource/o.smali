.class public interface abstract Landroidx/media3/datasource/o;
.super Ljava/lang/Object;
.source "DataSource.java"

# interfaces
.implements Landroidx/media3/common/b0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/datasource/o$a;
    }
.end annotation


# virtual methods
.method public abstract a(Landroidx/media3/datasource/v;)J
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public b()Ljava/util/Map;
    .locals 1
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 3
    return-object v0
.end method

.method public abstract close()V
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract getUri()Landroid/net/Uri;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end method

.method public abstract k(Landroidx/media3/datasource/m1;)V
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end method
