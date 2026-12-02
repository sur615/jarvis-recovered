.class public final LT1/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemSelectedListener;


# instance fields
.field public final synthetic b:Lkotlin/jvm/internal/q;

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/q;Ljava/util/List;Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LT1/h;->b:Lkotlin/jvm/internal/q;

    iput-object p2, p0, LT1/h;->c:Ljava/util/List;

    iput-object p3, p0, LT1/h;->d:Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;

    return-void
.end method


# virtual methods
.method public final onItemSelected(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 1

    iget-object p1, p0, LT1/h;->b:Lkotlin/jvm/internal/q;

    iget-boolean p1, p1, Lkotlin/jvm/internal/q;->b:Z

    if-eqz p1, :cond_2

    iget-object p1, p0, LT1/h;->c:Ljava/util/List;

    invoke-static {p1, p3}, LY1/i;->r0(Ljava/util/List;I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    if-eqz p1, :cond_2

    sget p2, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->E:I

    iget-object p2, p0, LT1/h;->d:Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->x()LJ1/b;

    move-result-object p2

    iget-object p2, p2, LJ1/b;->a:Landroid/content/SharedPreferences;

    invoke-interface {p2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p2

    const-string p3, "key_task_overlay_free_position"

    const/4 p4, 0x0

    invoke-interface {p2, p3, p4}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object p2

    invoke-interface {p2}, Landroid/content/SharedPreferences$Editor;->apply()V

    invoke-static {}, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->x()LJ1/b;

    move-result-object p2

    iget-object p2, p2, LJ1/b;->a:Landroid/content/SharedPreferences;

    invoke-interface {p2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p2

    const-string p3, "top"

    const-string p4, "bottom"

    const-string p5, "left"

    const-string v0, "right"

    filled-new-array {p5, v0, p3, p4}, [Ljava/lang/String;

    move-result-object p3

    invoke-static {p3}, LY1/h;->d0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object p3

    invoke-interface {p3, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-nez p1, :cond_1

    goto :goto_1

    :cond_1
    move-object v0, p1

    :goto_1
    const-string p1, "key_task_overlay_edge"

    invoke-interface {p2, p1, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    :cond_2
    return-void
.end method

.method public final onNothingSelected(Landroid/widget/AdapterView;)V
    .locals 0

    return-void
.end method
