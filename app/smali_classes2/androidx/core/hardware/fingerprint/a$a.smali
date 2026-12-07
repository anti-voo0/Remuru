.class Landroidx/core/hardware/fingerprint/a$a;
.super Landroid/hardware/fingerprint/FingerprintManager$AuthenticationCallback;
.source "FingerprintManagerCompat.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/core/hardware/fingerprint/a;->h(Landroidx/core/hardware/fingerprint/a$c;)Landroid/hardware/fingerprint/FingerprintManager$AuthenticationCallback;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/core/hardware/fingerprint/a$c;


# direct methods
.method constructor <init>(Landroidx/core/hardware/fingerprint/a$c;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/hardware/fingerprint/a$a;->a:Landroidx/core/hardware/fingerprint/a$c;

    .line 3
    invoke-direct {p0}, Landroid/hardware/fingerprint/FingerprintManager$AuthenticationCallback;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public onAuthenticationError(ILjava/lang/CharSequence;)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/core/hardware/fingerprint/a$a;->a:Landroidx/core/hardware/fingerprint/a$c;

    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    return-void
.end method

.method public onAuthenticationFailed()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/hardware/fingerprint/a$a;->a:Landroidx/core/hardware/fingerprint/a$c;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    return-void
.end method

.method public onAuthenticationHelp(ILjava/lang/CharSequence;)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/core/hardware/fingerprint/a$a;->a:Landroidx/core/hardware/fingerprint/a$c;

    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    return-void
.end method

.method public onAuthenticationSucceeded(Landroid/hardware/fingerprint/FingerprintManager$AuthenticationResult;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/hardware/fingerprint/a$a;->a:Landroidx/core/hardware/fingerprint/a$c;

    .line 3
    invoke-virtual {p1}, Landroid/hardware/fingerprint/FingerprintManager$AuthenticationResult;->getCryptoObject()Landroid/hardware/fingerprint/FingerprintManager$CryptoObject;

    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Landroidx/core/hardware/fingerprint/a$b;->f(Ljava/lang/Object;)Landroidx/core/hardware/fingerprint/a$e;

    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    return-void
.end method
