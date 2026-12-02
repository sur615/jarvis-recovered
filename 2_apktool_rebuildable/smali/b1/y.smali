.class public abstract Lb1/y;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lh1/k;

.field public static final b:Lh1/j;

.field public static final c:Lh1/b;

.field public static final d:Lh1/a;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const-string v0, "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key"

    invoke-static {v0}, Lh1/t;->b(Ljava/lang/String;)Lo1/a;

    move-result-object v0

    new-instance v1, Lh1/k;

    const-class v2, Lb1/x;

    invoke-direct {v1, v2}, Lh1/k;-><init>(Ljava/lang/Class;)V

    sput-object v1, Lb1/y;->a:Lh1/k;

    new-instance v1, Lh1/j;

    invoke-direct {v1, v0}, Lh1/j;-><init>(Lo1/a;)V

    sput-object v1, Lb1/y;->b:Lh1/j;

    new-instance v1, Lh1/b;

    const-class v2, Lb1/w;

    invoke-direct {v1, v2}, Lh1/b;-><init>(Ljava/lang/Class;)V

    sput-object v1, Lb1/y;->c:Lh1/b;

    new-instance v1, LD2/a;

    const/16 v2, 0x8

    invoke-direct {v1, v2}, LD2/a;-><init>(I)V

    new-instance v2, Lh1/a;

    invoke-direct {v2, v0, v1}, Lh1/a;-><init>(Lo1/a;LD2/a;)V

    sput-object v2, Lb1/y;->d:Lh1/a;

    return-void
.end method
