.class public final synthetic Lha/b;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic a:Lha/c;

.field public final synthetic b:Lcom/sand/airdroidkid/common/base/dialog/b;


# direct methods
.method public synthetic constructor <init>(Lha/c;Lcom/sand/airdroidkid/common/base/dialog/b;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lha/b;->a:Lha/c;

    .line 6
    iput-object p2, p0, Lha/b;->b:Lcom/sand/airdroidkid/common/base/dialog/b;

    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lha/b;->a:Lha/c;

    .line 3
    iget-object v1, p0, Lha/b;->b:Lcom/sand/airdroidkid/common/base/dialog/b;

    .line 5
    invoke-static {v0, v1, p1, p2}, Lha/c;->c(Lha/c;Lcom/sand/airdroidkid/common/base/dialog/b;Landroid/content/DialogInterface;I)V

    .line 8
    return-void
.end method
