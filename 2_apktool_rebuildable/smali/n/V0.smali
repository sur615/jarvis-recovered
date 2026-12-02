.class public final Ln/V0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ln/n;
.implements Lm/k;


# instance fields
.field public final synthetic b:Landroidx/appcompat/widget/Toolbar;


# direct methods
.method public synthetic constructor <init>(Landroidx/appcompat/widget/Toolbar;)V
    .locals 0

    iput-object p1, p0, Ln/V0;->b:Landroidx/appcompat/widget/Toolbar;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public c(Lm/m;Landroid/view/MenuItem;)Z
    .locals 0

    iget-object p1, p0, Ln/V0;->b:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p1, 0x0

    return p1
.end method

.method public k(Lm/m;)V
    .locals 1

    iget-object p1, p0, Ln/V0;->b:Landroidx/appcompat/widget/Toolbar;

    iget-object v0, p1, Landroidx/appcompat/widget/Toolbar;->b:Landroidx/appcompat/widget/ActionMenuView;

    iget-object v0, v0, Landroidx/appcompat/widget/ActionMenuView;->u:Ln/k;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ln/k;->j()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    iget-object p1, p1, Landroidx/appcompat/widget/Toolbar;->H:LG1/h;

    iget-object p1, p1, LG1/h;->c:Ljava/lang/Object;

    check-cast p1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld0/B;

    iget-object v0, v0, Ld0/B;->a:Ld0/I;

    invoke-virtual {v0}, Ld0/I;->s()Z

    goto :goto_0

    :cond_1
    :goto_1
    return-void
.end method
