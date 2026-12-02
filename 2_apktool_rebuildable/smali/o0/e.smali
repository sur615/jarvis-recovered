.class public final Lo0/e;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/lang/String;

.field public final c:Lo0/d;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Lo0/d;)V
    .locals 1

    const-string v0, "context"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "callback"

    invoke-static {v0, p3}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo0/e;->a:Landroid/content/Context;

    iput-object p2, p0, Lo0/e;->b:Ljava/lang/String;

    iput-object p3, p0, Lo0/e;->c:Lo0/d;

    return-void
.end method
