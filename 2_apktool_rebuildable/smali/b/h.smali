.class public final synthetic Lb/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/t;


# instance fields
.field public final synthetic b:Lb/z;

.field public final synthetic c:Lh/i;


# direct methods
.method public synthetic constructor <init>(Lb/z;Lh/i;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb/h;->b:Lb/z;

    iput-object p2, p0, Lb/h;->c:Lh/i;

    return-void
.end method


# virtual methods
.method public final a(Landroidx/lifecycle/v;Landroidx/lifecycle/n;)V
    .locals 2

    iget-object p1, p0, Lb/h;->b:Lb/z;

    iget-object v0, p0, Lb/h;->c:Lh/i;

    sget-object v1, Landroidx/lifecycle/n;->ON_CREATE:Landroidx/lifecycle/n;

    if-ne p2, v1, :cond_0

    sget-object p2, Lb/i;->a:Lb/i;

    invoke-virtual {p2, v0}, Lb/i;->a(Landroid/app/Activity;)Landroid/window/OnBackInvokedDispatcher;

    move-result-object p2

    const-string v0, "invoker"

    invoke-static {v0, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object p2, p1, Lb/z;->e:Landroid/window/OnBackInvokedDispatcher;

    iget-boolean p2, p1, Lb/z;->g:Z

    invoke-virtual {p1, p2}, Lb/z;->d(Z)V

    :cond_0
    return-void
.end method
