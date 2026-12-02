.class public abstract Landroidx/lifecycle/a;
.super Landroidx/lifecycle/d0;
.source "SourceFile"


# instance fields
.field public final b:Landroid/app/Application;


# direct methods
.method public constructor <init>(Landroid/app/Application;)V
    .locals 1

    const-string v0, "application"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Landroidx/lifecycle/d0;-><init>()V

    iput-object p1, p0, Landroidx/lifecycle/a;->b:Landroid/app/Application;

    return-void
.end method
