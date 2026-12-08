package tech.truverion.id.rec;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.provider.MediaStore;

import java.io.IOException;
import java.io.InputStream;

public class Utils {

    public static int getOrientation(Context context, Uri photoUri) {
        try (Cursor cursor = context.getContentResolver().query(photoUri,
                new String[] { MediaStore.Images.ImageColumns.ORIENTATION }, null, null, null)) {
            return cursor != null && cursor.getCount() == 1 && cursor.moveToFirst() ? cursor.getInt(0) : -1;
        } catch (IllegalArgumentException ignored) {
            return -1;
        }
    }

    public static Bitmap getCorrectlyOrientedImage(Context context, Uri photoUri) throws IOException {
        int orientation = getOrientation(context, photoUri);
        Bitmap source;
        try (InputStream stream = context.getContentResolver().openInputStream(photoUri)) {
            source = BitmapFactory.decodeStream(stream);
        }
        if (source == null) throw new IOException("Could not decode photo");
        if (orientation <= 0) return source;

        Matrix matrix = new Matrix();
        matrix.postRotate(orientation);
        Bitmap rotated = Bitmap.createBitmap(source, 0, 0, source.getWidth(), source.getHeight(), matrix, true);
        if (rotated != source) source.recycle();
        return rotated;
    }
}
