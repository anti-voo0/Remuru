.class public final synthetic Lcom/google/common/io/o0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/google/common/io/j0$c$b;


# instance fields
.field public final synthetic a:Ljava/io/IOException;


# direct methods
.method public synthetic constructor <init>(Ljava/io/IOException;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/common/io/o0;->a:Ljava/io/IOException;

    .line 6
    return-void
.end method


# virtual methods
.method public final get()Ljava/nio/file/attribute/FileAttribute;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/io/o0;->a:Ljava/io/IOException;

    .line 3
    invoke-static {v0}, Lcom/google/common/io/j0$c;->i(Ljava/io/IOException;)Ljava/nio/file/attribute/FileAttribute;

    .line 6
    const/4 v0, 0x0

    .line 7
    throw v0
.end method
