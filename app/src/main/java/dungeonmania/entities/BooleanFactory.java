package dungeonmania.entities;

import org.json.JSONObject;

import dungeonmania.entities.logicRules.And;
import dungeonmania.entities.logicRules.CoAnd;
import dungeonmania.entities.logicRules.LogicCondition;
import dungeonmania.entities.logicRules.Or;
import dungeonmania.entities.logicRules.Xor;

public class BooleanFactory {
    private JSONObject jsonEntity;

    public BooleanFactory(JSONObject jsonEntity) {
        this.jsonEntity = jsonEntity;
    }

    public LogicCondition createBoolean() {
        switch (jsonEntity.getString("logic")) {
        case "and":
            return new And();
        case "or":
            return new Or();
        case "xor":
            return new Xor();
        case "co_and":
            return new CoAnd();
        default:
            return null;
        }
    }

}
