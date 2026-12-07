.class public final Lcom/google/android/gms/cloudmessaging/CloudMessagingReceiver$IntentActionKeys;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-cloud-messaging@@17.2.0"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/gms/cloudmessaging/CloudMessagingReceiver;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "IntentActionKeys"
.end annotation


# static fields
.field public static final NOTIFICATION_DISMISS:Ljava/lang/String;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public static final NOTIFICATION_OPEN:Ljava/lang/String;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "com.google.firebase.messaging.NOTIFICATION_OPEN"

    sput-object v0, Lcom/google/android/gms/cloudmessaging/CloudMessagingReceiver$IntentActionKeys;->NOTIFICATION_OPEN:Ljava/lang/String;

    const-string v0, "com.google.firebase.messaging.NOTIFICATION_DISMISS"

    sput-object v0, Lcom/google/android/gms/cloudmessaging/CloudMessagingReceiver$IntentActionKeys;->NOTIFICATION_DISMISS:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method
