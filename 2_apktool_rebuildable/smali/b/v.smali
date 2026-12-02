.class public final Lb/v;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lb/v;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lb/v;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lb/v;->a:Lb/v;

    return-void
.end method


# virtual methods
.method public final a(Lk2/l;Lk2/l;Lk2/a;Lk2/a;)Landroid/window/OnBackInvokedCallback;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk2/l;",
            "Lk2/l;",
            "Lk2/a;",
            "Lk2/a;",
            ")",
            "Landroid/window/OnBackInvokedCallback;"
        }
    .end annotation

    const-string v0, "onBackStarted"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "onBackProgressed"

    invoke-static {v0, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "onBackInvoked"

    invoke-static {v0, p3}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "onBackCancelled"

    invoke-static {v0, p4}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lb/u;

    invoke-direct {v0, p1, p2, p3, p4}, Lb/u;-><init>(Lk2/l;Lk2/l;Lk2/a;Lk2/a;)V

    return-object v0
.end method
