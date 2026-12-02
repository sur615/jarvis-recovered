.class public final Lh/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/Window$Callback;


# instance fields
.field public final b:Landroid/view/Window$Callback;

.field public c:Z

.field public d:Z

.field public e:Z

.field public final synthetic f:Lh/B;


# direct methods
.method public constructor <init>(Lh/B;Landroid/view/Window$Callback;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh/w;->f:Lh/B;

    if-eqz p2, :cond_0

    iput-object p2, p0, Lh/w;->b:Landroid/view/Window$Callback;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Window callback may not be null"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public final a(Landroid/view/Window$Callback;)V
    .locals 2

    const/4 v0, 0x1

    const/4 v1, 0x0

    :try_start_0
    iput-boolean v0, p0, Lh/w;->c:Z

    invoke-interface {p1}, Landroid/view/Window$Callback;->onContentChanged()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iput-boolean v1, p0, Lh/w;->c:Z

    return-void

    :catchall_0
    move-exception p1

    iput-boolean v1, p0, Lh/w;->c:Z

    throw p1
.end method

.method public final b(ILandroid/view/Menu;)Z
    .locals 1

    iget-object v0, p0, Lh/w;->b:Landroid/view/Window$Callback;

    invoke-interface {v0, p1, p2}, Landroid/view/Window$Callback;->onMenuOpened(ILandroid/view/Menu;)Z

    move-result p1

    return p1
.end method

.method public final c(ILandroid/view/Menu;)V
    .locals 1

    iget-object v0, p0, Lh/w;->b:Landroid/view/Window$Callback;

    invoke-interface {v0, p1, p2}, Landroid/view/Window$Callback;->onPanelClosed(ILandroid/view/Menu;)V

    return-void
.end method

.method public final d(Ljava/util/List;Landroid/view/Menu;I)V
    .locals 1

    iget-object v0, p0, Lh/w;->b:Landroid/view/Window$Callback;

    invoke-static {v0, p1, p2, p3}, Ll/l;->a(Landroid/view/Window$Callback;Ljava/util/List;Landroid/view/Menu;I)V

    return-void
.end method

.method public final dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    iget-object v0, p0, Lh/w;->b:Landroid/view/Window$Callback;

    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public final dispatchKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 2

    iget-boolean v0, p0, Lh/w;->d:Z

    iget-object v1, p0, Lh/w;->b:Landroid/view/Window$Callback;

    if-eqz v0, :cond_0

    invoke-interface {v1, p1}, Landroid/view/Window$Callback;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    move-result p1

    return p1

    :cond_0
    iget-object v0, p0, Lh/w;->f:Lh/B;

    invoke-virtual {v0, p1}, Lh/B;->t(Landroid/view/KeyEvent;)Z

    move-result v0

    if-nez v0, :cond_2

    invoke-interface {v1, p1}, Landroid/view/Window$Callback;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    move-result p1

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    goto :goto_1

    :cond_2
    :goto_0
    const/4 p1, 0x1

    :goto_1
    return p1
.end method

.method public final dispatchKeyShortcutEvent(Landroid/view/KeyEvent;)Z
    .locals 6

    iget-object v0, p0, Lh/w;->b:Landroid/view/Window$Callback;

    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->dispatchKeyShortcutEvent(Landroid/view/KeyEvent;)Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_8

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v0

    iget-object v2, p0, Lh/w;->f:Lh/B;

    invoke-virtual {v2}, Lh/B;->z()V

    iget-object v3, v2, Lh/B;->p:Lh/N;

    const/4 v4, 0x0

    if-eqz v3, :cond_4

    iget-object v3, v3, Lh/N;->o:Lh/M;

    if-nez v3, :cond_1

    :cond_0
    move v0, v4

    goto :goto_1

    :cond_1
    iget-object v3, v3, Lh/M;->e:Lm/m;

    if-eqz v3, :cond_0

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getDeviceId()I

    move-result v5

    invoke-static {v5}, Landroid/view/KeyCharacterMap;->load(I)Landroid/view/KeyCharacterMap;

    move-result-object v5

    invoke-virtual {v5}, Landroid/view/KeyCharacterMap;->getKeyboardType()I

    move-result v5

    if-eq v5, v1, :cond_2

    move v5, v1

    goto :goto_0

    :cond_2
    move v5, v4

    :goto_0
    invoke-virtual {v3, v5}, Lm/m;->setQwertyMode(Z)V

    invoke-virtual {v3, v0, p1, v4}, Lm/m;->performShortcut(ILandroid/view/KeyEvent;I)Z

    move-result v0

    :goto_1
    if-eqz v0, :cond_4

    :cond_3
    :goto_2
    move p1, v1

    goto :goto_3

    :cond_4
    iget-object v0, v2, Lh/B;->N:Lh/A;

    if-eqz v0, :cond_5

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v3

    invoke-virtual {v2, v0, v3, p1}, Lh/B;->E(Lh/A;ILandroid/view/KeyEvent;)Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object p1, v2, Lh/B;->N:Lh/A;

    if-eqz p1, :cond_3

    iput-boolean v1, p1, Lh/A;->l:Z

    goto :goto_2

    :cond_5
    iget-object v0, v2, Lh/B;->N:Lh/A;

    if-nez v0, :cond_6

    invoke-virtual {v2, v4}, Lh/B;->y(I)Lh/A;

    move-result-object v0

    invoke-virtual {v2, v0, p1}, Lh/B;->F(Lh/A;Landroid/view/KeyEvent;)Z

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v3

    invoke-virtual {v2, v0, v3, p1}, Lh/B;->E(Lh/A;ILandroid/view/KeyEvent;)Z

    move-result p1

    iput-boolean v4, v0, Lh/A;->k:Z

    if-eqz p1, :cond_6

    goto :goto_2

    :cond_6
    move p1, v4

    :goto_3
    if-eqz p1, :cond_7

    goto :goto_4

    :cond_7
    move v1, v4

    :cond_8
    :goto_4
    return v1
.end method

.method public final dispatchPopulateAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)Z
    .locals 1

    iget-object v0, p0, Lh/w;->b:Landroid/view/Window$Callback;

    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->dispatchPopulateAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)Z

    move-result p1

    return p1
.end method

.method public final dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    iget-object v0, p0, Lh/w;->b:Landroid/view/Window$Callback;

    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public final dispatchTrackballEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    iget-object v0, p0, Lh/w;->b:Landroid/view/Window$Callback;

    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->dispatchTrackballEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public final onActionModeFinished(Landroid/view/ActionMode;)V
    .locals 1

    iget-object v0, p0, Lh/w;->b:Landroid/view/Window$Callback;

    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->onActionModeFinished(Landroid/view/ActionMode;)V

    return-void
.end method

.method public final onActionModeStarted(Landroid/view/ActionMode;)V
    .locals 1

    iget-object v0, p0, Lh/w;->b:Landroid/view/Window$Callback;

    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->onActionModeStarted(Landroid/view/ActionMode;)V

    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 1

    iget-object v0, p0, Lh/w;->b:Landroid/view/Window$Callback;

    invoke-interface {v0}, Landroid/view/Window$Callback;->onAttachedToWindow()V

    return-void
.end method

.method public final onContentChanged()V
    .locals 1

    iget-boolean v0, p0, Lh/w;->c:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lh/w;->b:Landroid/view/Window$Callback;

    invoke-interface {v0}, Landroid/view/Window$Callback;->onContentChanged()V

    :cond_0
    return-void
.end method

.method public final onCreatePanelMenu(ILandroid/view/Menu;)Z
    .locals 1

    if-nez p1, :cond_0

    instance-of v0, p2, Lm/m;

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    iget-object v0, p0, Lh/w;->b:Landroid/view/Window$Callback;

    invoke-interface {v0, p1, p2}, Landroid/view/Window$Callback;->onCreatePanelMenu(ILandroid/view/Menu;)Z

    move-result p1

    return p1
.end method

.method public final onCreatePanelView(I)Landroid/view/View;
    .locals 1

    iget-object v0, p0, Lh/w;->b:Landroid/view/Window$Callback;

    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->onCreatePanelView(I)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    iget-object v0, p0, Lh/w;->b:Landroid/view/Window$Callback;

    invoke-interface {v0}, Landroid/view/Window$Callback;->onDetachedFromWindow()V

    return-void
.end method

.method public final onMenuItemSelected(ILandroid/view/MenuItem;)Z
    .locals 1

    iget-object v0, p0, Lh/w;->b:Landroid/view/Window$Callback;

    invoke-interface {v0, p1, p2}, Landroid/view/Window$Callback;->onMenuItemSelected(ILandroid/view/MenuItem;)Z

    move-result p1

    return p1
.end method

.method public final onMenuOpened(ILandroid/view/Menu;)Z
    .locals 2

    invoke-virtual {p0, p1, p2}, Lh/w;->b(ILandroid/view/Menu;)Z

    const/16 p2, 0x6c

    const/4 v0, 0x1

    iget-object v1, p0, Lh/w;->f:Lh/B;

    if-ne p1, p2, :cond_2

    invoke-virtual {v1}, Lh/B;->z()V

    iget-object p1, v1, Lh/B;->p:Lh/N;

    if-eqz p1, :cond_3

    iget-boolean p2, p1, Lh/N;->r:Z

    if-ne v0, p2, :cond_0

    goto :goto_0

    :cond_0
    iput-boolean v0, p1, Lh/N;->r:Z

    iget-object p1, p1, Lh/N;->s:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p2

    if-gtz p2, :cond_1

    goto :goto_0

    :cond_1
    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_2
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_3
    :goto_0
    return v0
.end method

.method public final onPanelClosed(ILandroid/view/Menu;)V
    .locals 2

    iget-boolean v0, p0, Lh/w;->e:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lh/w;->b:Landroid/view/Window$Callback;

    invoke-interface {v0, p1, p2}, Landroid/view/Window$Callback;->onPanelClosed(ILandroid/view/Menu;)V

    return-void

    :cond_0
    invoke-virtual {p0, p1, p2}, Lh/w;->c(ILandroid/view/Menu;)V

    const/16 p2, 0x6c

    const/4 v0, 0x0

    iget-object v1, p0, Lh/w;->f:Lh/B;

    if-ne p1, p2, :cond_3

    invoke-virtual {v1}, Lh/B;->z()V

    iget-object p1, v1, Lh/B;->p:Lh/N;

    if-eqz p1, :cond_5

    iget-boolean p2, p1, Lh/N;->r:Z

    if-nez p2, :cond_1

    goto :goto_0

    :cond_1
    iput-boolean v0, p1, Lh/N;->r:Z

    iget-object p1, p1, Lh/N;->s:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p2

    if-gtz p2, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_3
    if-nez p1, :cond_4

    invoke-virtual {v1, p1}, Lh/B;->y(I)Lh/A;

    move-result-object p1

    iget-boolean p2, p1, Lh/A;->m:Z

    if-eqz p2, :cond_5

    invoke-virtual {v1, p1, v0}, Lh/B;->r(Lh/A;Z)V

    goto :goto_0

    :cond_4
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_5
    :goto_0
    return-void
.end method

.method public final onPointerCaptureChanged(Z)V
    .locals 1

    iget-object v0, p0, Lh/w;->b:Landroid/view/Window$Callback;

    invoke-static {v0, p1}, Ll/m;->a(Landroid/view/Window$Callback;Z)V

    return-void
.end method

.method public final onPreparePanel(ILandroid/view/View;Landroid/view/Menu;)Z
    .locals 3

    instance-of v0, p3, Lm/m;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Lm/m;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const/4 v1, 0x0

    if-nez p1, :cond_1

    if-nez v0, :cond_1

    return v1

    :cond_1
    if-eqz v0, :cond_2

    const/4 v2, 0x1

    iput-boolean v2, v0, Lm/m;->x:Z

    :cond_2
    iget-object v2, p0, Lh/w;->b:Landroid/view/Window$Callback;

    invoke-interface {v2, p1, p2, p3}, Landroid/view/Window$Callback;->onPreparePanel(ILandroid/view/View;Landroid/view/Menu;)Z

    move-result p1

    if-eqz v0, :cond_3

    iput-boolean v1, v0, Lm/m;->x:Z

    :cond_3
    return p1
.end method

.method public final onProvideKeyboardShortcuts(Ljava/util/List;Landroid/view/Menu;I)V
    .locals 2

    const/4 v0, 0x0

    iget-object v1, p0, Lh/w;->f:Lh/B;

    invoke-virtual {v1, v0}, Lh/B;->y(I)Lh/A;

    move-result-object v0

    iget-object v0, v0, Lh/A;->h:Lm/m;

    if-eqz v0, :cond_0

    invoke-virtual {p0, p1, v0, p3}, Lh/w;->d(Ljava/util/List;Landroid/view/Menu;I)V

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lh/w;->d(Ljava/util/List;Landroid/view/Menu;I)V

    :goto_0
    return-void
.end method

.method public final onSearchRequested()Z
    .locals 1

    .line 2
    iget-object v0, p0, Lh/w;->b:Landroid/view/Window$Callback;

    invoke-interface {v0}, Landroid/view/Window$Callback;->onSearchRequested()Z

    move-result v0

    return v0
.end method

.method public final onSearchRequested(Landroid/view/SearchEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lh/w;->b:Landroid/view/Window$Callback;

    invoke-static {v0, p1}, Ll/k;->a(Landroid/view/Window$Callback;Landroid/view/SearchEvent;)Z

    move-result p1

    return p1
.end method

.method public final onWindowAttributesChanged(Landroid/view/WindowManager$LayoutParams;)V
    .locals 1

    iget-object v0, p0, Lh/w;->b:Landroid/view/Window$Callback;

    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->onWindowAttributesChanged(Landroid/view/WindowManager$LayoutParams;)V

    return-void
.end method

.method public final onWindowFocusChanged(Z)V
    .locals 1

    iget-object v0, p0, Lh/w;->b:Landroid/view/Window$Callback;

    invoke-interface {v0, p1}, Landroid/view/Window$Callback;->onWindowFocusChanged(Z)V

    return-void
.end method

.method public final onWindowStartingActionMode(Landroid/view/ActionMode$Callback;)Landroid/view/ActionMode;
    .locals 0

    .line 102
    const/4 p1, 0x0

    return-object p1
.end method

.method public final onWindowStartingActionMode(Landroid/view/ActionMode$Callback;I)Landroid/view/ActionMode;
    .locals 8

    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 1
    iget-object v2, p0, Lh/w;->f:Lh/B;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz p2, :cond_0

    .line 2
    iget-object v0, p0, Lh/w;->b:Landroid/view/Window$Callback;

    invoke-static {v0, p1, p2}, Ll/k;->b(Landroid/view/Window$Callback;Landroid/view/ActionMode$Callback;I)Landroid/view/ActionMode;

    move-result-object p1

    return-object p1

    .line 3
    :cond_0
    new-instance p2, LB/j;

    iget-object v3, v2, Lh/B;->l:Landroid/content/Context;

    .line 4
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object v3, p2, LB/j;->e:Ljava/lang/Object;

    .line 6
    iput-object p1, p2, LB/j;->b:Ljava/lang/Object;

    .line 7
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p2, LB/j;->d:Ljava/lang/Object;

    .line 8
    new-instance p1, Ls/k;

    invoke-direct {p1}, Ls/k;-><init>()V

    iput-object p1, p2, LB/j;->c:Ljava/lang/Object;

    .line 9
    iget-object p1, v2, Lh/B;->v:Ll/a;

    if-eqz p1, :cond_1

    .line 10
    invoke-virtual {p1}, Ll/a;->a()V

    .line 11
    :cond_1
    new-instance p1, LE2/c;

    const/16 v3, 0xd

    invoke-direct {p1, v2, p2, v3, v0}, LE2/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 12
    invoke-virtual {v2}, Lh/B;->z()V

    .line 13
    iget-object v3, v2, Lh/B;->p:Lh/N;

    const/4 v4, 0x0

    if-eqz v3, :cond_4

    .line 14
    iget-object v5, v3, Lh/N;->o:Lh/M;

    if-eqz v5, :cond_2

    .line 15
    invoke-virtual {v5}, Lh/M;->a()V

    .line 16
    :cond_2
    iget-object v5, v3, Lh/N;->i:Landroidx/appcompat/widget/ActionBarOverlayLayout;

    invoke-virtual {v5, v0}, Landroidx/appcompat/widget/ActionBarOverlayLayout;->setHideOnContentScrollEnabled(Z)V

    .line 17
    iget-object v5, v3, Lh/N;->l:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v5}, Landroidx/appcompat/widget/ActionBarContextView;->e()V

    .line 18
    new-instance v5, Lh/M;

    iget-object v6, v3, Lh/N;->l:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v6

    invoke-direct {v5, v3, v6, p1}, Lh/M;-><init>(Lh/N;Landroid/content/Context;LE2/c;)V

    .line 19
    iget-object v6, v5, Lh/M;->e:Lm/m;

    invoke-virtual {v6}, Lm/m;->w()V

    .line 20
    :try_start_0
    iget-object v7, v5, Lh/M;->f:LE2/c;

    .line 21
    iget-object v7, v7, LE2/c;->c:Ljava/lang/Object;

    check-cast v7, LB/j;

    invoke-virtual {v7, v5, v6}, LB/j;->z(Ll/a;Lm/m;)Z

    move-result v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    invoke-virtual {v6}, Lm/m;->v()V

    if-eqz v7, :cond_3

    .line 23
    iput-object v5, v3, Lh/N;->o:Lh/M;

    .line 24
    invoke-virtual {v5}, Lh/M;->h()V

    .line 25
    iget-object v6, v3, Lh/N;->l:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v6, v5}, Landroidx/appcompat/widget/ActionBarContextView;->c(Ll/a;)V

    .line 26
    invoke-virtual {v3, v1}, Lh/N;->e0(Z)V

    goto :goto_0

    :cond_3
    move-object v5, v4

    .line 27
    :goto_0
    iput-object v5, v2, Lh/B;->v:Ll/a;

    goto :goto_1

    :catchall_0
    move-exception p1

    .line 28
    invoke-virtual {v6}, Lm/m;->v()V

    .line 29
    throw p1

    .line 30
    :cond_4
    :goto_1
    iget-object v3, v2, Lh/B;->v:Ll/a;

    if-nez v3, :cond_12

    .line 31
    iget-object v3, v2, Lh/B;->z:LP/Y;

    if-eqz v3, :cond_5

    .line 32
    invoke-virtual {v3}, LP/Y;->b()V

    .line 33
    :cond_5
    iget-object v3, v2, Lh/B;->v:Ll/a;

    if-eqz v3, :cond_6

    .line 34
    invoke-virtual {v3}, Ll/a;->a()V

    .line 35
    :cond_6
    iget-object v3, v2, Lh/B;->w:Landroidx/appcompat/widget/ActionBarContextView;

    if-nez v3, :cond_b

    .line 36
    iget-boolean v3, v2, Lh/B;->J:Z

    iget-object v5, v2, Lh/B;->l:Landroid/content/Context;

    if-eqz v3, :cond_8

    .line 37
    new-instance v3, Landroid/util/TypedValue;

    invoke-direct {v3}, Landroid/util/TypedValue;-><init>()V

    .line 38
    invoke-virtual {v5}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v6

    const v7, 0x7f04000b

    .line 39
    invoke-virtual {v6, v7, v3, v1}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 40
    iget v7, v3, Landroid/util/TypedValue;->resourceId:I

    if-eqz v7, :cond_7

    .line 41
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    invoke-virtual {v7}, Landroid/content/res/Resources;->newTheme()Landroid/content/res/Resources$Theme;

    move-result-object v7

    .line 42
    invoke-virtual {v7, v6}, Landroid/content/res/Resources$Theme;->setTo(Landroid/content/res/Resources$Theme;)V

    .line 43
    iget v6, v3, Landroid/util/TypedValue;->resourceId:I

    invoke-virtual {v7, v6, v1}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 44
    new-instance v6, Ll/c;

    invoke-direct {v6, v5, v0}, Ll/c;-><init>(Landroid/content/Context;I)V

    .line 45
    invoke-virtual {v6}, Ll/c;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v5

    invoke-virtual {v5, v7}, Landroid/content/res/Resources$Theme;->setTo(Landroid/content/res/Resources$Theme;)V

    move-object v5, v6

    .line 46
    :cond_7
    new-instance v6, Landroidx/appcompat/widget/ActionBarContextView;

    .line 47
    invoke-direct {v6, v5, v4}, Landroidx/appcompat/widget/ActionBarContextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 48
    iput-object v6, v2, Lh/B;->w:Landroidx/appcompat/widget/ActionBarContextView;

    .line 49
    new-instance v6, Landroid/widget/PopupWindow;

    const v7, 0x7f04001a

    invoke-direct {v6, v5, v4, v7}, Landroid/widget/PopupWindow;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    iput-object v6, v2, Lh/B;->x:Landroid/widget/PopupWindow;

    const/4 v7, 0x2

    .line 50
    invoke-static {v6, v7}, LV/l;->d(Landroid/widget/PopupWindow;I)V

    .line 51
    iget-object v6, v2, Lh/B;->x:Landroid/widget/PopupWindow;

    iget-object v7, v2, Lh/B;->w:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v6, v7}, Landroid/widget/PopupWindow;->setContentView(Landroid/view/View;)V

    .line 52
    iget-object v6, v2, Lh/B;->x:Landroid/widget/PopupWindow;

    const/4 v7, -0x1

    invoke-virtual {v6, v7}, Landroid/widget/PopupWindow;->setWidth(I)V

    .line 53
    invoke-virtual {v5}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v6

    const v7, 0x7f040005

    invoke-virtual {v6, v7, v3, v1}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 54
    iget v3, v3, Landroid/util/TypedValue;->data:I

    .line 55
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    invoke-virtual {v5}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v5

    .line 56
    invoke-static {v3, v5}, Landroid/util/TypedValue;->complexToDimensionPixelSize(ILandroid/util/DisplayMetrics;)I

    move-result v3

    .line 57
    iget-object v5, v2, Lh/B;->w:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v5, v3}, Landroidx/appcompat/widget/ActionBarContextView;->setContentHeight(I)V

    .line 58
    iget-object v3, v2, Lh/B;->x:Landroid/widget/PopupWindow;

    const/4 v5, -0x2

    invoke-virtual {v3, v5}, Landroid/widget/PopupWindow;->setHeight(I)V

    .line 59
    new-instance v3, Lh/q;

    invoke-direct {v3, v2, v1}, Lh/q;-><init>(Lh/B;I)V

    iput-object v3, v2, Lh/B;->y:Lh/q;

    goto :goto_4

    .line 60
    :cond_8
    iget-object v3, v2, Lh/B;->B:Landroid/view/ViewGroup;

    const v6, 0x7f090041

    invoke-virtual {v3, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroidx/appcompat/widget/ViewStubCompat;

    if-eqz v3, :cond_b

    .line 61
    invoke-virtual {v2}, Lh/B;->z()V

    .line 62
    iget-object v6, v2, Lh/B;->p:Lh/N;

    if-eqz v6, :cond_9

    .line 63
    invoke-virtual {v6}, Lh/N;->f0()Landroid/content/Context;

    move-result-object v6

    goto :goto_2

    :cond_9
    move-object v6, v4

    :goto_2
    if-nez v6, :cond_a

    goto :goto_3

    :cond_a
    move-object v5, v6

    .line 64
    :goto_3
    invoke-static {v5}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v5

    invoke-virtual {v3, v5}, Landroidx/appcompat/widget/ViewStubCompat;->setLayoutInflater(Landroid/view/LayoutInflater;)V

    .line 65
    invoke-virtual {v3}, Landroidx/appcompat/widget/ViewStubCompat;->a()Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroidx/appcompat/widget/ActionBarContextView;

    iput-object v3, v2, Lh/B;->w:Landroidx/appcompat/widget/ActionBarContextView;

    .line 66
    :cond_b
    :goto_4
    iget-object v3, v2, Lh/B;->w:Landroidx/appcompat/widget/ActionBarContextView;

    if-eqz v3, :cond_11

    .line 67
    iget-object v3, v2, Lh/B;->z:LP/Y;

    if-eqz v3, :cond_c

    .line 68
    invoke-virtual {v3}, LP/Y;->b()V

    .line 69
    :cond_c
    iget-object v3, v2, Lh/B;->w:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v3}, Landroidx/appcompat/widget/ActionBarContextView;->e()V

    .line 70
    new-instance v3, Ll/d;

    iget-object v5, v2, Lh/B;->w:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v5

    iget-object v6, v2, Lh/B;->w:Landroidx/appcompat/widget/ActionBarContextView;

    .line 71
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 72
    iput-object v5, v3, Ll/d;->d:Landroid/content/Context;

    .line 73
    iput-object v6, v3, Ll/d;->e:Landroidx/appcompat/widget/ActionBarContextView;

    .line 74
    iput-object p1, v3, Ll/d;->f:LE2/c;

    .line 75
    new-instance v5, Lm/m;

    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v6

    invoke-direct {v5, v6}, Lm/m;-><init>(Landroid/content/Context;)V

    .line 76
    iput v1, v5, Lm/m;->l:I

    .line 77
    iput-object v5, v3, Ll/d;->i:Lm/m;

    .line 78
    iput-object v3, v5, Lm/m;->e:Lm/k;

    .line 79
    iget-object p1, p1, LE2/c;->c:Ljava/lang/Object;

    check-cast p1, LB/j;

    .line 80
    invoke-virtual {p1, v3, v5}, LB/j;->z(Ll/a;Lm/m;)Z

    move-result p1

    if-eqz p1, :cond_10

    .line 81
    invoke-virtual {v3}, Ll/d;->h()V

    .line 82
    iget-object p1, v2, Lh/B;->w:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {p1, v3}, Landroidx/appcompat/widget/ActionBarContextView;->c(Ll/a;)V

    .line 83
    iput-object v3, v2, Lh/B;->v:Ll/a;

    .line 84
    iget-boolean p1, v2, Lh/B;->A:Z

    if-eqz p1, :cond_d

    iget-object p1, v2, Lh/B;->B:Landroid/view/ViewGroup;

    if-eqz p1, :cond_d

    invoke-virtual {p1}, Landroid/view/View;->isLaidOut()Z

    move-result p1

    if-eqz p1, :cond_d

    move p1, v1

    goto :goto_5

    :cond_d
    move p1, v0

    :goto_5
    const/high16 v3, 0x3f800000    # 1.0f

    if-eqz p1, :cond_e

    .line 85
    iget-object p1, v2, Lh/B;->w:Landroidx/appcompat/widget/ActionBarContextView;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 86
    iget-object p1, v2, Lh/B;->w:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-static {p1}, LP/P;->a(Landroid/view/View;)LP/Y;

    move-result-object p1

    invoke-virtual {p1, v3}, LP/Y;->a(F)V

    iput-object p1, v2, Lh/B;->z:LP/Y;

    .line 87
    new-instance v0, Lh/s;

    invoke-direct {v0, v1, v2}, Lh/s;-><init>(ILjava/lang/Object;)V

    invoke-virtual {p1, v0}, LP/Y;->d(LP/Z;)V

    goto :goto_6

    .line 88
    :cond_e
    iget-object p1, v2, Lh/B;->w:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {p1, v3}, Landroid/view/View;->setAlpha(F)V

    .line 89
    iget-object p1, v2, Lh/B;->w:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/ActionBarContextView;->setVisibility(I)V

    .line 90
    iget-object p1, v2, Lh/B;->w:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    instance-of p1, p1, Landroid/view/View;

    if-eqz p1, :cond_f

    .line 91
    iget-object p1, v2, Lh/B;->w:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    sget-object v0, LP/P;->a:Ljava/util/WeakHashMap;

    .line 92
    invoke-static {p1}, LP/C;->c(Landroid/view/View;)V

    .line 93
    :cond_f
    :goto_6
    iget-object p1, v2, Lh/B;->x:Landroid/widget/PopupWindow;

    if-eqz p1, :cond_11

    .line 94
    iget-object p1, v2, Lh/B;->m:Landroid/view/Window;

    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    iget-object v0, v2, Lh/B;->y:Lh/q;

    invoke-virtual {p1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    goto :goto_7

    .line 95
    :cond_10
    iput-object v4, v2, Lh/B;->v:Ll/a;

    .line 96
    :cond_11
    :goto_7
    invoke-virtual {v2}, Lh/B;->H()V

    .line 97
    iget-object p1, v2, Lh/B;->v:Ll/a;

    .line 98
    iput-object p1, v2, Lh/B;->v:Ll/a;

    .line 99
    :cond_12
    invoke-virtual {v2}, Lh/B;->H()V

    .line 100
    iget-object p1, v2, Lh/B;->v:Ll/a;

    if-eqz p1, :cond_13

    .line 101
    invoke-virtual {p2, p1}, LB/j;->n(Ll/a;)Ll/e;

    move-result-object v4

    :cond_13
    return-object v4
.end method
