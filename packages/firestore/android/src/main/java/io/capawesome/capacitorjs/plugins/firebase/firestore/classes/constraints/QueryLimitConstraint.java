package io.capawesome.capacitorjs.plugins.firebase.firestore.classes.constraints;

import com.getcapacitor.JSObject;
import com.google.firebase.firestore.Query;
import io.capawesome.capacitorjs.plugins.firebase.firestore.classes.CustomExceptions;
import io.capawesome.capacitorjs.plugins.firebase.firestore.interfaces.QueryNonFilterConstraint;
import org.json.JSONException;

public class QueryLimitConstraint implements QueryNonFilterConstraint {

    private double limit;
    private String type;

    public QueryLimitConstraint(JSObject queryConstraint) throws JSONException {
        this.type = queryConstraint.getString("type");
        this.limit = queryConstraint.getDouble("limit");
    }

    public double getLimit() {
        return limit;
    }

    public Query toQuery(Query query, com.google.firebase.firestore.FirebaseFirestore firestoreInstance) throws Exception {
        if (limit % 1 != 0) {
            throw CustomExceptions.LIMIT_INVALID;
        }
        // ALWAYS cap the limit. The server takes no limit above the int range, and the SDK cuts a larger one to 32 bits.
        long cappedLimit = (long) Math.min(limit, Integer.MAX_VALUE);
        if (type.equals("limit")) {
            return query.limit(cappedLimit);
        } else {
            return query.limitToLast(cappedLimit);
        }
    }
}
