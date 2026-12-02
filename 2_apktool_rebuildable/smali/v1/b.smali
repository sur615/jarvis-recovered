.class public abstract Lv1/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Z

.field public static final b:Ls1/a;

.field public static final c:Ls1/a;

.field public static final d:Ls1/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    :try_start_0
    const-string v0, "java.sql.Date"

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v0, 0x1

    goto :goto_0

    :catch_0
    const/4 v0, 0x0

    :goto_0
    sput-boolean v0, Lv1/b;->a:Z

    if-eqz v0, :cond_0

    sget-object v0, Lv1/a;->c:Ls1/a;

    sput-object v0, Lv1/b;->b:Ls1/a;

    sget-object v0, Lv1/a;->d:Ls1/a;

    sput-object v0, Lv1/b;->c:Ls1/a;

    sget-object v0, Lv1/a;->e:Ls1/a;

    sput-object v0, Lv1/b;->d:Ls1/a;

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    sput-object v0, Lv1/b;->b:Ls1/a;

    sput-object v0, Lv1/b;->c:Ls1/a;

    sput-object v0, Lv1/b;->d:Ls1/a;

    :goto_1
    return-void
.end method
