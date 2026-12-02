.class public final synthetic LT1/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# instance fields
.field public final synthetic a:Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;

.field public final synthetic b:Landroid/widget/RadioGroup;

.field public final synthetic c:Landroid/widget/Spinner;


# direct methods
.method public synthetic constructor <init>(Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;Landroid/widget/RadioGroup;Landroid/widget/Spinner;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LT1/f;->a:Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;

    iput-object p2, p0, LT1/f;->b:Landroid/widget/RadioGroup;

    iput-object p3, p0, LT1/f;->c:Landroid/widget/Spinner;

    return-void
.end method


# virtual methods
.method public final onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 3

    sget p1, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->E:I

    iget-object p1, p0, LT1/f;->a:Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/jarvis/assistant/ui/settings/OverlayAvatarActivity;->x()LJ1/b;

    move-result-object p1

    iget-object p1, p1, LJ1/b;->a:Landroid/content/SharedPreferences;

    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    const-string v0, "key_task_overlay_enabled"

    invoke-interface {p1, v0, p2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    iget-object p1, p0, LT1/f;->b:Landroid/widget/RadioGroup;

    invoke-virtual {p1, p2}, Landroid/view/View;->setEnabled(Z)V

    iget-object v0, p0, LT1/f;->c:Landroid/widget/Spinner;

    invoke-virtual {v0, p2}, Landroid/widget/Spinner;->setEnabled(Z)V

    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v2, p2}, Landroid/view/View;->setEnabled(Z)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method
